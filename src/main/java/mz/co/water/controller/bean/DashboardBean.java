package mz.co.water.controller.bean;
import mz.co.water.service.IDashboardService; import org.springframework.stereotype.Component; import org.springframework.context.annotation.Scope;
@Component @Scope("session") public class DashboardBean{
 private final IDashboardService service; public DashboardBean(IDashboardService s){service=s;}
 public IDashboardService getService(){return service;}
}
