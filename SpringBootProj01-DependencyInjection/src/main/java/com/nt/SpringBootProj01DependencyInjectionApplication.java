package com.nt;

import java.util.Calendar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nt.beans.WishMessageGenerator;

@SpringBootApplication
public class SpringBootProj01DependencyInjectionApplication {
	
	 public SpringBootProj01DependencyInjectionApplication() {
		System.out.println(
				"SpringBootProj01DependencyInjectionApplication::0-ParamConstructor()");
	}
   @Bean(name="cal")
	public Calendar createCalendar() {
	   System.out.println("SpringBootProj01DependencyInjectionApplication.createCalendar()");
		return Calendar.getInstance();//return GregorianCalendar class(subClass of Calendar )object
	}
	public static void main(String[] args) {
		  
		System.out.println("Spring boot Application Started"); 
		System.out.println("Main method(-)");
		//BootStrap /Boot Spring boot and get IOC Container ref
		ApplicationContext ctx=SpringApplication.run(SpringBootProj01DependencyInjectionApplication.class, args);
		System.out.println("IOC Container class name"+ctx.getClass());
		System.out.println("===========================");
		//get target class object   
		WishMessageGenerator generator=ctx.getBean("wmg",WishMessageGenerator.class);
		System.out.println("=============");
		//Invoke the business method
		String result=generator.generateWishMessage("imran");
		System.out.println("Wish Message is::"+ result);
		
		//close Container          
		((ConfigurableApplicationContext) ctx).close();
	}
  
}
    