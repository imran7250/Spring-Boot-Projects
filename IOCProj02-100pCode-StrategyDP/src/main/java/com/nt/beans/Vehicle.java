package com.nt.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("vehicle")
//All Spring Beans are taken as final classes (StrategyDP-Rule#3)
public final class Vehicle {
                                                                         
	@Autowired //For field level Dependency Injection
	@Qualifier("engineType")    
	private Engine engg;//HAS-A property (composition:StrategyDP-Rule#1)
	    //HAS-A property type is Interface type StrategyDP-Rule#2)   
	    // All Dependent classes are implement common Interface  StrategyDP-Rule#2)  
	
	public Vehicle() {
		System.out.println("Vehicle::0-ParamConstructor");
	} 
	
	//bussiness.method using the dependent
	public void journey(String startPlace, String endPlace) {
		engg.start();
		System.out.println("Vihcle::Journey started at::"+startPlace);  
		System.out.println("Journey is going on.........");
		
		engg.stop();
		System.out.println("Vihcle::Journey Stopped at::"+endPlace);
		System.out.println("Journey is stopped.......");
	}
}
