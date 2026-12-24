package mz.co.water.controller.rest;
import mz.co.water.service.IDashboardService; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/v1/dashboard") public class DashboardRestController{
 private final IDashboardService service; public DashboardRestController(IDashboardService s){service=s;}
 @GetMapping("/summary") public Map<String,Object> summary(){Map<String,Object> m=new LinkedHashMap<>();
  m.put("totalCustomers",service.getTotalCustomers());m.put("activeConnections",service.getActiveConnections());
  m.put("totalInvoices",service.getTotalInvoices());m.put("overdueInvoices",service.getOverdueInvoices());
  m.put("totalBilled",service.getTotalBilled());m.put("totalReceived",service.getTotalReceived());m.put("totalDebt",service.getTotalDebt());
  m.put("monthConsumption",service.getMonthConsumption());m.put("monthBilled",service.getMonthBilled());m.put("monthReceived",service.getMonthReceived());
  return m;}
}
