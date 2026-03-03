package in.taduka.Appconfig;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"in.taduka"})
public class Appconfig {
 public Appconfig() {
	 System.out.println("Appconfig");
	 
 }
 
 
}
