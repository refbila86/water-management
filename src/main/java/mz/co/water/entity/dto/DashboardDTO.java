package mz.co.water.entity.dto;
import java.math.BigDecimal; import java.time.*;
public class DashboardDTO {
 private long totalCustomers;
 private long activeConnections;
 private long suspendedConnections;
 private long totalZones;
 private long totalInvoices;
 private long overdueInvoices;
 private BigDecimal totalBilled;
 private BigDecimal totalReceived;
 private BigDecimal totalDebt;
 private BigDecimal monthConsumption;
 private BigDecimal monthBilled;
 private BigDecimal monthReceived;
 public long getTotalCustomers(){return totalCustomers;} public void setTotalCustomers(long totalCustomers){this.totalCustomers=totalCustomers;}
 public long getActiveConnections(){return activeConnections;} public void setActiveConnections(long activeConnections){this.activeConnections=activeConnections;}
 public long getSuspendedConnections(){return suspendedConnections;} public void setSuspendedConnections(long suspendedConnections){this.suspendedConnections=suspendedConnections;}
 public long getTotalZones(){return totalZones;} public void setTotalZones(long totalZones){this.totalZones=totalZones;}
 public long getTotalInvoices(){return totalInvoices;} public void setTotalInvoices(long totalInvoices){this.totalInvoices=totalInvoices;}
 public long getOverdueInvoices(){return overdueInvoices;} public void setOverdueInvoices(long overdueInvoices){this.overdueInvoices=overdueInvoices;}
 public BigDecimal getTotalBilled(){return totalBilled;} public void setTotalBilled(BigDecimal totalBilled){this.totalBilled=totalBilled;}
 public BigDecimal getTotalReceived(){return totalReceived;} public void setTotalReceived(BigDecimal totalReceived){this.totalReceived=totalReceived;}
 public BigDecimal getTotalDebt(){return totalDebt;} public void setTotalDebt(BigDecimal totalDebt){this.totalDebt=totalDebt;}
 public BigDecimal getMonthConsumption(){return monthConsumption;} public void setMonthConsumption(BigDecimal monthConsumption){this.monthConsumption=monthConsumption;}
 public BigDecimal getMonthBilled(){return monthBilled;} public void setMonthBilled(BigDecimal monthBilled){this.monthBilled=monthBilled;}
 public BigDecimal getMonthReceived(){return monthReceived;} public void setMonthReceived(BigDecimal monthReceived){this.monthReceived=monthReceived;}
}
