package com.nt.runner;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.document.DrivingLicense;
import com.nt.document.Person;
import com.nt.service.IRTOMgmtService;

@Component
public class OneToOneAssociationTestRunner implements CommandLineRunner {

	@Autowired
	private IRTOMgmtService service;
	@Override
	public void run(String... args) throws Exception {
		
		// parent to child
		
//		try {
//			Person per=new Person("Imran","Bihar");
//			DrivingLicense license=new DrivingLicense(546374L,"2-whiller",LocalDate.now());
//			// child to parent
//			per.setLicenseDetails(license);
//			
//			System.out.println(service.registerPersonWithDrivingLicense(per));
//			
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
//	    System.out.println("=================Parent to Child============================");
//	    service.fetchAllPersonDetails().forEach(per->{
//	    	System.out.println("Parent::"+per);
//	    	DrivingLicense license=per.getLicenseDetails();
//	    	System.out.println("Child::"+license);
//	    });
			
		
		//child to parent
		try {
			Person per=new Person("ImranAhmad","Bihar");
			DrivingLicense license=new DrivingLicense(546374L,"4-whiller",LocalDate.now());
			//child to parent
			license.setPersonDetails(per);
			
			System.out.println(service.registerLicenseWithPerson(license));
			
		}catch(Exception e) {
			e.printStackTrace(); 
		}
		
		
//    System.out.println("================= Child to parent============================");
    service.fetchAllLicenseDetails().forEach(lic->{
    	System.out.println("Child::"+lic);
    	Person parent=lic.getPersonDetails();
    	System.out.println("Parent::"+parent );
    });
		
	}//Run method

}//class
