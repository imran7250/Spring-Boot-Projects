package com.nt.runner;

import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.document.Medal;
import com.nt.document.Player;
import com.nt.document.Sport;
import com.nt.service.ISportMgmtService;

@Component
public class OneToManyAssociationTestRunner implements CommandLineRunner {
  
	@Autowired
	private ISportMgmtService service;	
	
	@Override
	public void run(String... args) throws Exception {
	
		try {
			//child class objs1
			Sport sport1=new Sport(new Random().nextInt(1000),"badminton",new String[] {"racket","scock","net"});
			Sport sport2=new Sport(new Random().nextInt(1000),"tenis",new String[] {"racket","t.ball","net"});
			
			//child class objs2
			Medal medal1=new Medal("Olympic-Gold","Gold","Tokyo-olympic","Tokyo");
			Medal medal2=new Medal("CWG-Sliver","Sliver","CWG-Japan","Tokyo");
			
			//parent class objs
			Player player=new Player(new Random().nextInt(10000),
					                 "Sindhy",					
					                  "Hyd",
					                  Set.of(sport1,sport2),
					                   Map.of("medal1",medal1,"medal2",medal2)); 
			//Invoke the message
			System.out.println(service.registerPlayerWithSportsAndMedals(player));
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("===================find All() Operation=====================");
		service.fetchAllPlayersInfo().forEach(per->{
			System.out.println("Parent"+per);
			//Access child1 object
			Set<Sport>sports=per.getSports();
			sports.forEach(sport->{
			System.out.println("Child1"+sport);
			});
			
			//Access child2 object
			Map<String,Medal> medals=per.getMedals();
			medals.forEach((type,medal)->{
				System.out.println("Child2"+type+"..."+medal);
			});
			
		});
		
		
		
		}//runner method
		
		

	}//class


