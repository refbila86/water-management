package mz.co.water;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
@SpringBootApplication
public class WaterManagementApplication extends SpringBootServletInitializer{
 public static void main(String[] args){SpringApplication.run(WaterManagementApplication.class,args);}
 @Override protected SpringApplicationBuilder configure(SpringApplicationBuilder b){return b.sources(WaterManagementApplication.class);}
}
