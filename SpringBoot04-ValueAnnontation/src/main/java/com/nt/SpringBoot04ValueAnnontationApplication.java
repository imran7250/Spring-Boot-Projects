package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.beans.Hospital;

@SpringBootApplication
public class SpringBoot04ValueAnnontationApplication {

	public static void main(String[] args) {
		//Get IOC Container
	ApplicationContext ctx=SpringApplication.run(SpringBoot04ValueAnnontationApplication.class, args);
	//Get Spring Bean class Object
	Hospital hsptl=ctx.getBean("hsptl",Hospital.class);
	//Invoke the method
	System.out.println("Spring bean class object data"+hsptl);
	
	//close the container
	((ConfigurableApplicationContext) ctx).close();
	System.out.println("=========================");
	}

}
       