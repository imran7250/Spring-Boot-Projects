//WishMessageGenerator.java(Target class)
package com.nt.beans; // Correct


import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wmg") // Spring bean cofiguration having "wmg" as the bean id
public class WishMessageGenerator {
   // HAS-A Property
	@Autowired // Annotation marking the HAS-A Property for Dependency injection/management
	private LocalDateTime ldt; // by default ldt holds null... but after injection/wiring this null will be 
	                            // replaced with Dependent LocalDateTime class object
   
	
	public WishMessageGenerator() {
		System.out.println("WishMessageGenerator::0-ParamConstructor");
	}
	//b.method
	public String generateWishMessage(String user) {
		System.out.println(ldt);  
		//get current hour
		int hour=ldt.getHour();
		//write business logic     
		 if(hour<12) {
			 return "Good Morning"+user;
		 }
		 else if(hour<16) {
			 return "Good After Noon"+user;
		 }
		 else if(hour<20) {
			 return "Good Evening"+user;
		 }else {
			 return "Good Night"+user;
		 }
		
		
	}  
  
}
