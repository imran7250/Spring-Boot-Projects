package com.nt.runner;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.PersonInfo;
import com.nt.service.IPersonInfoMgmtService;


@Component
public class DateTimeValuesRunnerTest implements CommandLineRunner {
   
	
    @Autowired	
	private IPersonInfoMgmtService service;
    
	@Override
	public void run(String... args) throws Exception {
	
		 PersonInfo info=new PersonInfo();
		 info.setPname("Imran");
		 info.setPage("22");
		 info.setDob(LocalDate.of(2003, 10, 8));
		 info.setTob(LocalTime.of(8,30,8));
		 info.setDoj(LocalDateTime.of(2026,1,30,11,35));
		 System.out.println(service.registerPerson(info));
		 System.out.println(".............................................");
		 service.fetchAllPersonDetails().forEach(System.out::println);   
	}
   
}
