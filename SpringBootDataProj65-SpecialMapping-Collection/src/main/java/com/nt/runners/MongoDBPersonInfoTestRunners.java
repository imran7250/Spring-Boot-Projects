package com.nt.runners;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.document.PersonInfo;
import com.nt.service.IPersonInfoMgmtService;

@Component
public class MongoDBPersonInfoTestRunners implements CommandLineRunner {

	@Autowired
	private IPersonInfoMgmtService service;
	@Override
	public void run(String... args) throws Exception {
		
		try {
		Properties props=new Properties();
		props.put("Adhar", 43505362);
		props.put("VoterId", 11223344);
       PersonInfo info=new PersonInfo(new Random().nextInt(1000),"Imran","Ara",
    		                                                      new String[] {"red","Green","black"},
    		                                                      List.of("Faiz","Riju"),
    		                                                      Set.of(9999999999L,8888888888L),
    		                                                      Map.of("PUNB",4357263746L,"Airte",783696858L),    		                                                      
    		                                                    	props);	  
   System.out.println(service.registerPerson(info));
		}catch(Exception e) {
			e.printStackTrace();
		}
	}//Runner Method

}//class
     