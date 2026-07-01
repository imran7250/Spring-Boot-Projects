package com.nt.test;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.beans.Vehicle;
import com.nt.config.AppConfig;

public class StrategyDPTest {

	public static void main(String[] args) {
		//create IOC Container
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		System.out.println("==================================");
		//Get Target class object
		Vehicle vehicle=ctx.getBean("vehicle",Vehicle.class);
		// Invoke the business Method
		vehicle.journey("Delhi","Dubai");  
		
		// close Container  
		ctx.close();       
	}

}  
           