package com.nt.runners;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.document.Tourist;
import com.nt.service.ITouristMgmtService;

@Component
public class MongoDBQueryTestRunner implements CommandLineRunner {

	@Autowired
	private ITouristMgmtService service;
	@Override
	public void run(String... args) throws Exception {
   
//	  System.out.println(".................Start with U................................");
//	  service.fetchTouristByNativePlaceRegEx("^U").forEach(System.out::println);//Start with U
//	  System.out.println(".........................Ends with a................................");
//	  service.fetchTouristByNativePlaceRegEx("a$").forEach(System.out::println);//Ends with a
//	  System.out.println(".........................Contains a.............................");
//	  service.fetchTouristByNativePlaceRegEx("a").forEach(System.out::println);    
		
//		System.out.println("......find tourist Sorted By name..........");
//		service.fetchTouristSortedByName().forEach(System.out::println);
		
//		System.out.println("==============delete tourist with no contact number==========");
//		System.out.println("delete document with no contact Number:"+service.deleteTouristsWithNoContactNumber());
	
		System.out.println("=========================================");
		System.out.println("Does the tourist exists without vaccination:"+service.isThereTouristsWithOutVaccination());
	}//Runner Method

}//class
      