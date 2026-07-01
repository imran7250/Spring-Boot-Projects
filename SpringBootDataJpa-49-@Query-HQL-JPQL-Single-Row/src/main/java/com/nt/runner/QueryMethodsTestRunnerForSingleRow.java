package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.model.Movie;
import com.nt.repository.IMovieRepo;
   
@Component
public class QueryMethodsTestRunnerForSingleRow implements CommandLineRunner {
   
	@Autowired
	private IMovieRepo repo;// IMemory proxy class object of our Repository(I) will be injected
	@Override
	public void run(String... args) throws Exception {
//     
//		Movie movie=repo.fetchMovieDataByMname("K.G.F");
//		if(movie != null) {
//		System.out.println("K.G.F Movie details are::"+movie);  
//		}	else {
//			System.out.println("Movie not found");                   
//		}
//	     
//		System.out.println("==========================================");
//		 Object data=repo.fetchMoviePartialDataByMname("K.G.F");  
//	     Object result[]=(Object[])data;
//	     for(Object val:result) {
//	    	 System.out.print(val+"  ");  
//	     }
//	     System.out.println();
//	     
//	     
//	     System.out.println("===========================================");
//	     String year=repo.fetchMovieSingleDataByMname("K.G.F");
//	     System.out.println("K.G.F Movie release year is::"+year);     
//	     
//	     System.out.println("===============================================");
//	     System.out.println("Max rating movie is::"+repo.fetchMaxRatingMovie());    
         
//             
//	     System.out.println("=================================================");
//	     Object results1[]=(Object[])repo.fetchAggregateDataOnMovies();
//	     System.out.println("Max rating::"+results1[0]);
//	     System.out.println("Min rating::"+results1[1]);
//	    // System.out.println("Avg rating::"+results1[2]);     
//	     System.out.println("Count of Movies::"+results1[2]);
//	    // System.out.println("Avg of Year::"+results1[4]);   
//	     System.out.println("Sum of Year::"+results1[3]);   
	            
	     System.out.println("===============================");
	     repo.fetchMaxRatingMovies().forEach(System.out::println);   
	            
	} 
} 
                     