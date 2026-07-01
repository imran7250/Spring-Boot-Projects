package com.nt.test;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;

import comt.nt.beans.WishMessageGenerator;



public class DependencyManagementTest {
    
	public static void main(String[] args) {
		// create IOC Container
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);  
		
		// get target class object
		WishMessageGenerator generator=ctx.getBean("wmg",WishMessageGenerator.class);  
		
		// invoke the business method
		String result = generator.generateWishMessage("Imran");
		System.out.println("OutPut::" + result);
       
		// close IOC container
		ctx.close();
	}
}  
     