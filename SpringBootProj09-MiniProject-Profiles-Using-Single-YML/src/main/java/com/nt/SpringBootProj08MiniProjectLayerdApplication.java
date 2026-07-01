package com.nt;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import com.mchange.v2.c3p0.ComboPooledDataSource;
import com.nt.controller.PayrollSystemController;
import com.nt.model.Employee;

@SpringBootApplication
public class SpringBootProj08MiniProjectLayerdApplication {
    
	// Activate "prod" profile
	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(SpringBootProj08MiniProjectLayerdApplication.class);
		app.setAdditionalProfiles("prod");  // You can change to "dev" if needed
		ApplicationContext ctx = app.run(args);

		PayrollSystemController controller = ctx.getBean("controller", PayrollSystemController.class);

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter desgs1");
		String desgs1 = sc.next().toUpperCase();
		System.out.println("Enter desgs2");
		String desgs2 = sc.next().toUpperCase();
		System.out.println("Enter desgs3");
		String desgs3 = sc.next().toUpperCase();

		try {
			List<Employee> listEmps = controller.showEmpsDetailsByDesgs(desgs1, desgs2, desgs3);
			for (Employee e : listEmps) {
				System.out.println(e);
			}
		} catch (SQLException se) {
			se.printStackTrace();
			System.out.println("Internal DB Problem");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Internal unknown problem");
		}

		((ConfigurableApplicationContext) ctx).close();
	}

	@Bean(name = "c3p0Ds")
	@Profile("prod") // Only load when 'prod' profile is active
	public ComboPooledDataSource createC3P0Ds() throws Exception {
		System.out.println("SpringBootProj08MiniProjectLayerdApplication.createC3P0Ds()");
		ComboPooledDataSource cds = new ComboPooledDataSource();
		cds.setDriverClass("com.mysql.cj.jdbc.Driver");
		cds.setJdbcUrl("jdbc:mysql://localhost:3306/imrandb"); // ✅ Removed leading space
		cds.setUser("root");
		cds.setPassword("imran@786");
		return cds;
	}
}
