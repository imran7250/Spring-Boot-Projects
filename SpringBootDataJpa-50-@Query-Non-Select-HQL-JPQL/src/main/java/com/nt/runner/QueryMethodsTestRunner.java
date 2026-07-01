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
        System.out.println("updatting " +repo.modifyRatingByMovieName(9.9f, "K.G.F")+"for Movies");
        
        System.out.println("=========================================");
        System.out.println("deletting Movie "+repo.deleteMovieByYearRange("2000","2010"));   
	}//run(-)    
                          
} //class
                  