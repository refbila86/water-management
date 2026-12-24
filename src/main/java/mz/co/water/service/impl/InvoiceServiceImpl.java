package mz.co.water.service.impl;
import mz.co.water.service.IInvoiceService;
import mz.co.water.entity.*; import mz.co.water.entity.enums.*; import mz.co.water.repository.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal; import java.time.LocalDate; import java.util.*;
@Service public class InvoiceServiceImpl implements IInvoiceService{
 private final IInvoiceRepository invoiceRepository; private final IMeterReadingRepository readingRepository;
 private final ITariffRepository tariffRepository; private final ICompanySettingsRepository settingsRepository;
 public InvoiceServiceImpl(IInvoiceRepository i,IMeterReadingRepository r,ITariffRepository t,ICompanySettingsRepository s){invoiceRepository=i;readingRepository=r;tariffRepository=t;settingsRepository=s;}
 @Transactional(readOnly=true) @Override public List<InvoiceEntity> findAll(){return invoiceRepository.findAll();}
 @Transactional(readOnly=true) @Override public InvoiceEntity findById(Long id){
  InvoiceEntity e=invoiceRepository.findById(id);
  if(e!=null){
   if(e.getConnection()!=null){ e.getConnection().getConnectionNumber(); if(e.getConnection().getCustomer()!=null){ e.getConnection().getCustomer().getName(); } if(e.getConnection().getZone()!=null){ e.getConnection().getZone().getName(); e.getConnection().getZone().getLocation(); } }
   if(e.getCreatedBy()!=null){ e.getCreatedBy().getName(); }
   if(e.getItems()!=null){ e.getItems().size(); }
  }
  return e;
 }
 @Transactional(readOnly=true) @Override public List<InvoiceEntity> findByConnection(Long id){return invoiceRepository.findByConnection(id);}
 @Transactional(readOnly=true) @Override public List<InvoiceEntity> findUnpaidByConnection(Long id){return invoiceRepository.findUnpaidByConnection(id);}
 @Transactional @Override public InvoiceEntity issue(WaterConnectionEntity connection,Integer month,Integer year,BigDecimal currentReading,
   Map<InvoiceItemTypeEnum,BigDecimal> charges,String observations,UserAccountEntity createdBy){return issue(connection,month,year,currentReading,charges,observations,createdBy,false);}
 @Transactional @Override public InvoiceEntity issue(WaterConnectionEntity connection,Integer month,Integer year,BigDecimal currentReading,Map<InvoiceItemTypeEnum,BigDecimal> charges,String observations,UserAccountEntity createdBy,boolean meterChanged){
  if(!invoiceRepository.findByConnectionAndPeriod(connection.getId(),month,year).isEmpty())
   throw new IllegalStateException("Ja existe factura para esta ligacao neste periodo");
  TariffEntity tariff=tariffRepository.findActive();
  if(tariff==null) throw new IllegalStateException("Sem tarifa activa");
  MeterReadingEntity last=readingRepository.findLastByConnection(connection.getId());
  BigDecimal previous=(last==null||meterChanged)?BigDecimal.ZERO:last.getCurrentReading();
  if(currentReading.compareTo(previous)<0) throw new IllegalStateException("Leitura actual menor que a anterior");
  MeterReadingEntity reading=new MeterReadingEntity(); reading.setConnection(connection); reading.setMonth(month); reading.setYear(year);
  reading.setPreviousReading(previous); reading.setCurrentReading(currentReading); reading.setReadingDate(LocalDate.now()); reading.setMeterChanged(meterChanged); reading.calculate();
  reading=readingRepository.save(reading);
  InvoiceEntity invoice=new InvoiceEntity(); invoice.setConnection(connection); invoice.setReading(reading);
  invoice.setMonth(month); invoice.setYear(year); invoice.setIssueDate(LocalDate.now());
  List<CompanySettingsEntity> settings=settingsRepository.findAll();
  int dueDays=settings.isEmpty()||settings.get(0).getDueDays()==null?15:settings.get(0).getDueDays();
  invoice.setDueDate(LocalDate.now().plusDays(dueDays));
  Long max=invoiceRepository.maxInvoiceNumber(); invoice.setInvoiceNumber(max==null?1L:max+1);
  invoice.setPreviousReading(previous); invoice.setCurrentReading(currentReading); invoice.setConsumption(reading.getConsumption());
  invoice.setUnitPrice(tariff.getUnitPrice()); invoice.setMinimumBillable(tariff.getMinimumBillable());
  invoice.setPaidAmount(BigDecimal.ZERO); invoice.setObservations(observations); invoice.setCreatedBy(createdBy);
  BigDecimal billable=reading.getConsumption().max(tariff.getMinimumBillable());
  InvoiceItemEntity consumption=new InvoiceItemEntity(); consumption.setType(InvoiceItemTypeEnum.CONSUMPTION);
  consumption.setDescription("Consumo de agua"); consumption.setQuantity(billable); consumption.setUnitPrice(tariff.getUnitPrice());
  consumption.setAmount(billable.multiply(tariff.getUnitPrice())); invoice.addItem(consumption);
  if(charges!=null) charges.forEach((type,amount)->{ if(amount!=null&&amount.signum()>0){
   InvoiceItemEntity item=new InvoiceItemEntity(); item.setType(type); item.setDescription(type.name());
   item.setQuantity(BigDecimal.ONE); item.setUnitPrice(amount); item.setAmount(amount); invoice.addItem(item);}});
  invoice.recalculate(); return invoiceRepository.save(invoice);
 }
 @Transactional @Override public void cancel(Long id,String reason){
  if(reason==null||reason.isBlank()) throw new IllegalStateException("Motivo de anulacao obrigatorio");
  InvoiceEntity i=invoiceRepository.findById(id);
  if(i.getStatus()==InvoiceStatusEnum.CANCELLED) throw new IllegalStateException("Factura ja anulada");
  i.setStatus(InvoiceStatusEnum.CANCELLED);i.setCancelReason(reason);invoiceRepository.save(i);}
 /** Saldo calculado na hora: soma das facturas nao pagas da ligacao. */
 @Transactional(readOnly=true) @Override public BigDecimal getConnectionBalance(Long connectionId){
  return invoiceRepository.findUnpaidByConnection(connectionId).stream().map(InvoiceEntity::getBalance).reduce(BigDecimal.ZERO,BigDecimal::add);}
 /** Multa automatica: 20% (CompanySettings) como linha LATE_FEE, uma unica vez por factura vencida. */
 @Transactional @Override public int applyLateFees(){
  List<CompanySettingsEntity> settings=settingsRepository.findAll();
  BigDecimal pct=settings.isEmpty()||settings.get(0).getLateFeePercentage()==null?new BigDecimal("20"):settings.get(0).getLateFeePercentage();
  int applied=0;
  for(InvoiceEntity i:invoiceRepository.findAll()){
   if(i.getStatus()==InvoiceStatusEnum.CANCELLED||i.getStatus()==InvoiceStatusEnum.PAID) continue;
   if(i.getDueDate()==null||!i.getDueDate().isBefore(LocalDate.now())||i.getBalance().signum()<=0) continue;
   boolean exists=i.getItems().stream().anyMatch(it->it.getType()==InvoiceItemTypeEnum.LATE_FEE);
   if(exists) continue;
   BigDecimal fee=i.getBalance().multiply(pct).divide(new BigDecimal("100"),2,java.math.RoundingMode.HALF_UP);
   InvoiceItemEntity item=new InvoiceItemEntity(); item.setType(InvoiceItemTypeEnum.LATE_FEE);
   item.setDescription("Multa por atraso "+pct+"%"); item.setQuantity(BigDecimal.ONE); item.setUnitPrice(fee); item.setAmount(fee);
   i.addItem(item); i.recalculate(); invoiceRepository.save(i); applied++;}
  return applied;}
 @Transactional @Override public void delete(Long id){invoiceRepository.delete(id);}
}
