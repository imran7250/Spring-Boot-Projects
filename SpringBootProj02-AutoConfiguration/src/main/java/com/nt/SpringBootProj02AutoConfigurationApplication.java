package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.dao.EmployeeDAO;

@SpringBootApplication
public class SpringBootProj02AutoConfigurationApplication {

	public static void main(String[] args) {
		// Get IOC Container		
		ApplicationContext ctx=SpringApplication.run(SpringBootProj02AutoConfigurationApplication.class, args);
		//Get DAO class object reference 
		EmployeeDAO dao=ctx.getBean("empDAO",EmployeeDAO.class);
		// invoke the method
		try {
			System.out.println("Emps count is::"+dao.getEmpsCount());
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		// close container
		((ConfigurableApplicationContext) ctx).close();
	}//main method

}//class
