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
      System.out.println("==============Query method excutations=====");
//      List<Movie> list=repo.searchMoviesByIdRange(1, 22);
//      list.forEach(System.out::println);  
      
      repo.searchMoviesByMnames("RRR","Jawan","K.G.F").forEach(System.out::println);   
      System.out.println("==============================");
      repo. searchMoviesByMnames1("RRR","Jawan","K.G.F").forEach(System.out::println);   
      
      System.out.println("=========================");
      repo.fetchMovieDetailsByRatingAndYear(4.0f, "2020","2021", "2023").forEach(row->{
    	   for(Object val:row) {
    		   System.out.print(val+" ");
    	   }
    	   System.out.println();  
      });
      
       System.out.println("============================");
      repo.fetchMovieByYearRange("2020","2023").forEach(System.out::println);
	}    
                        
} 
               