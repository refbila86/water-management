package mz.co.water.service.impl;
import mz.co.water.service.IPaymentService;
import mz.co.water.entity.*; import mz.co.water.repository.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal; import java.time.LocalDate; import java.util.List;
@Service public class PaymentServiceImpl implements IPaymentService{
 private final IPaymentRepository paymentRepository; private final IInvoiceRepository invoiceRepository;
 public PaymentServiceImpl(IPaymentRepository p,IInvoiceRepository i){paymentRepository=p;invoiceRepository=i;}
 @Transactional(readOnly=true) @Override public List<PaymentEntity> findAll(){return paymentRepository.findAll();}
 /** Recebe dinheiro da ligacao e distribui pelas facturas mais antigas primeiro. */
 @Transactional @Override public PaymentEntity receive(WaterConnectionEntity connection,BigDecimal amount,mz.co.water.entity.enums.PaymentMethodEnum method,String reference,UserAccountEntity receivedBy){
  List<InvoiceEntity> unpaid=invoiceRepository.findUnpaidByConnection(connection.getId());
  BigDecimal debt=unpaid.stream().map(InvoiceEntity::getBalance).reduce(BigDecimal.ZERO,BigDecimal::add);
  if(amount.compareTo(debt)>0) throw new IllegalStateException("Valor superior a divida da ligacao: "+debt);
  PaymentEntity payment=new PaymentEntity(); payment.setConnection(connection); payment.setAmount(amount);
  payment.setPaymentDate(LocalDate.now()); payment.setMethod(method); payment.setReference(reference); payment.setReceivedBy(receivedBy);
  BigDecimal remaining=amount;
  for(InvoiceEntity invoice:unpaid){ if(remaining.signum()<=0)break;
   BigDecimal allocated=remaining.min(invoice.getBalance());
   PaymentAllocationEntity allocation=new PaymentAllocationEntity(); allocation.setPayment(payment);
   allocation.setInvoice(invoice); allocation.setAmount(allocated); payment.getAllocations().add(allocation);
   invoice.setPaidAmount(invoice.getPaidAmount().add(allocated)); invoice.recalculate(); invoiceRepository.save(invoice);
   remaining=remaining.subtract(allocated); }
  return paymentRepository.save(payment);
 }
}
