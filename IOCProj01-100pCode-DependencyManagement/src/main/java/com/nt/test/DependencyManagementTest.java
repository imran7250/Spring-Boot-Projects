package com.nt.test;
import com.nt.beans.WishMessageGenerator;   // 

import java.time.LocalDateTime;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;  



public class DependencyManagementTest {
    
	public static void main(String[] args) {
		// create IOC Container
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);  
		
		// get target class object
		WishMessageGenerator generator=ctx.getBean("wmg",WishMessageGenerator.class);  
		
		// invoke the business method
		String result = generator.generateWishMessage("Imran");
		System.out.println("OutPut::" + result);
		
		System.out.println("===============");
		LocalDateTime ldt=ctx.getBean("createLDT",LocalDateTime.class);
		System.out.println(ldt);
             
		// close IOC container
		ctx.close();
	}
}
     