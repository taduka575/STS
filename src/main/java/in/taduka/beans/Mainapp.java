package in.taduka.beans;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.taduka.Appconfig.Appconfig;

public class Mainapp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new AnnotationConfigApplicationContext(Appconfig.class);
       Motor m1= context.getBean(Motor.class);
       System.out.println(m1.hashCode());
       Motor m2= context.getBean(Motor.class);
       System.out.println(m2.hashCode());
	}

}
