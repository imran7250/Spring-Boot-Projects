package com.nt;

import java.io.Closeable;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.controller.PayrollSystemController;
import com.nt.model.Employee;

@SpringBootApplication
public class SpringBootProj02MiniProjectLayerdApplication {

	public static void main(String[] args) {
		// get IOC Container
		ApplicationContext ctx=SpringApplication.run(SpringBootProj02MiniProjectLayerdApplication.class, args);
		//get controller class object
		PayrollSystemController controller=ctx.getBean("controller",PayrollSystemController.class);
		//gather input from end user
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter desgs1");
		String desgs1=sc.next().toUpperCase();
		System.out.println("Enter desgs2");
		String desgs2=sc.next().toUpperCase();
		System.out.println("Enter desgs3");
		String desgs3=sc.next().toUpperCase();
		//invoke method
		try {
			List<Employee> listEmps=controller.showEmpsDetailsByDesgs(desgs1, desgs2, desgs3);
			for(Employee e:listEmps) {
				System.out.println(e);
			}
		}//try
		catch(SQLException se) {
			se.printStackTrace();
			System.out.println("Internal DB Problem");
		}
		catch(Exception e) {   
			e.printStackTrace();
			System.out.println("Internal unknown problem");
		}//for
		
		//close container
	     ((ConfigurableApplicationContext) ctx).close();
	}//main

}//class

