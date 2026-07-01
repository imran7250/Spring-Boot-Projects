package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.beans.CustomerInfo;

@SpringBootApplication
public class SpringBoot05ConfigurationPropertiesAnnotationApplication {

	public static void main(String[] args) {
		//Get IOC Container object
		ApplicationContext ctx=SpringApplication.run(SpringBoot05ConfigurationPropertiesAnnotationApplication.class, args);
	   // Get Spring bean class object
		CustomerInfo info=ctx.getBean("custInfo",CustomerInfo.class);
		// invoke the business method
		System.out.println("Customer info object data"+info);
		
		// close the container
		((ConfigurableApplicationContext) ctx).close();
	}
   
}
