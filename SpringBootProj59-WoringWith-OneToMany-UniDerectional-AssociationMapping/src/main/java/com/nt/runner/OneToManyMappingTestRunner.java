package com.nt.runner;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Person;
import com.nt.entity.PhoneNumber;
import com.nt.service.IOneToManyMappingMgmtService;

@Component
public class OneToManyMappingTestRunner implements CommandLineRunner {
	@Autowired
	private IOneToManyMappingMgmtService service;
	@Override
	public void run(String... args) throws Exception {
		
	/*
       //Prepare Child Object
		PhoneNumber ph=new PhoneNumber();
		ph.setContactNo(9999999999L);ph.setNumberType("Office");
		ph.setProvider("Airtel");		
		PhoneNumber ph1=new PhoneNumber();  
		ph1.setContactNo(8888888888L);ph1.setNumberType("Residence");
		ph1.setProvider("Vi");
		
		//Prepare Parent Object
		Person per=new Person();
		per.setPname("Imran");per.setPaddrs("Bihar");
		per.setPhonesinfo(Set.of(ph,ph1));
		
		try {
			//invoke method
			System.out.println(service.saveDataUsingParent(per));
		}//
		catch(Exception e) {
			e.printStackTrace();
		}//catch  
		   */
		 
		 
		//....................................
		
		//service.loadDataUsingParent();
		
		//.......................................
		//service.deleteParentAndItsChilds(1001);
		
		//......................
		service.deleteAllPhoneNumbersOfAPerson(1001);      
	}//Runner()
	

}//class
