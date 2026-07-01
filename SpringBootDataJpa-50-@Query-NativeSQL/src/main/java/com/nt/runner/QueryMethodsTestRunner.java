package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.model.Movie;
import com.nt.repository.IMovieRepo;
   
@Component
public class QueryMethodsTestRunner implements CommandLineRunner {
   
	@Autowired
	private IMovieRepo repo;// IMemory proxy class object of our Repository(I) will be injected
	@Override
	public void run(String... args) throws Exception {
        
//		int result=repo.registerMovie(28,"Housefull", 7.0f, "2019");
//		System.out.println(result==0?"Movie not registered":"Movie registered");
		
		System.out.println(".................................");
		System.out.println("date and time is::"+repo.fetchSysDate());  
		
		int result=repo.createTempTable();
		System.out.println(result);  
		
	}//run(-)    
                                  
} //class
                  