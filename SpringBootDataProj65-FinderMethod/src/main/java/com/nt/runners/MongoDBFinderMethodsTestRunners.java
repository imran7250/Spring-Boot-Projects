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
public class MongoDBFinderMethodsTestRunners implements CommandLineRunner {

	@Autowired
	private ITouristMgmtService service;
	@Override
	public void run(String... args) throws Exception {
    //===================finder Method===========================================
	//	service.fetchTouristByNativePlaceAscOrder("USA").forEach(System.out::println);
		System.out.println("..........................................");
		Tourist tourist=service.fetchByTouristContactNo(88888888888l);
		if(tourist==null) {
			System.out.println("Tourist not found");
		}
		else {
			System.out.println("Tourist details::"+tourist);
		}
	}//Runner Method

}//class
     