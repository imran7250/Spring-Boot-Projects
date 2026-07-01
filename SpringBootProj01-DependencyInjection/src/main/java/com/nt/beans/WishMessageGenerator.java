package com.nt.beans;

import java.util.Calendar;

import com.nt.SpringBootProj01DependencyInjectionApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wmg")
public class WishMessageGenerator {

    private final SpringBootProj01DependencyInjectionApplication springBootProj01DependencyInjectionApplication;
    
	@Autowired
	private Calendar calendar;
	
	public WishMessageGenerator(SpringBootProj01DependencyInjectionApplication springBootProj01DependencyInjectionApplication) {
		System.out.println("WishMessageGenerator::0-ParamConstructor");
		this.springBootProj01DependencyInjectionApplication = springBootProj01DependencyInjectionApplication;
	}
	//b.method
	public String generateWishMessage(String user) {  
		System.out.println("WishMessageGenerator.generateWishMessage()");
		 int hour=calendar.get(Calendar.HOUR_OF_DAY);
		 
		 if(hour<12) {
			 return "Good Morning::"+user;
		 }
		 else if(hour<16) {
			 return "Good Afternoon::"+user;
		 }
		 else if(hour<20) {      
			 return "Good Evening::"+user;
		 }else {   
			 return "Good Night::"+user;
		 }
	}
} 
