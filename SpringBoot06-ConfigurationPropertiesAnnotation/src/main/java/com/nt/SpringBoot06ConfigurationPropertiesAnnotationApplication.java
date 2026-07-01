package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.beans.PersonInfo;

@SpringBootApplication
public class SpringBoot06ConfigurationPropertiesAnnotationApplication {

	public static void main(String[] args) {
		ApplicationContext ctx=SpringApplication.run(SpringBoot06ConfigurationPropertiesAnnotationApplication.class, args);
		//Get Target class object
		PersonInfo person=ctx.getBean("pinfo",PersonInfo.class);
		// invoke the method
		System.out.println("person info object details::"+person);
		
		//close container
		((ConfigurableApplicationContext) ctx).close();
	}

}   
