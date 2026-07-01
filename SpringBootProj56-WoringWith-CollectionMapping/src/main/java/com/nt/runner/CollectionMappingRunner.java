package com.nt.runner;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.EmployeeInfo;
import com.nt.service.IEmployeeMgmtService;

@Component
public class CollectionMappingRunner implements CommandLineRunner {

	@Autowired
	private IEmployeeMgmtService service;
	@Override
	public void run(String... args) throws Exception {
		//save object
		/*
		try {
			 //prepare object
			EmployeeInfo info=new EmployeeInfo(null,"Imran",
					                            List.of("Faiz","Riju","Saniya"),
					                             Set.of(99999L,88888L),
					                              Map.of("adhar","5345452","VoterId","456346337") 
					                              );  
				               
			System.out.println(service.registerEmployee(info));
			
		 }catch(Exception e) {
			 e.printStackTrace();   
		 }
             */
		System.out.println(".......................All Employee Details are.........................");
		service.getAllEmployeeInfo().forEach(System.out::println);
	}//Runner

}//class
