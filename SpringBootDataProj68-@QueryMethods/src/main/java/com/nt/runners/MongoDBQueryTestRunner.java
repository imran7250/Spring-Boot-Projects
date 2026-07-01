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
   
		service.fetchAllTouristByNativePlace("USA").forEach(System.out::println);
		System.out.println(".........................................................");
		//service.fetchAllTouristByNativePlaceAndAge("USA", 20).forEach(System.out::println);
	}//Runner Method

}//class
      