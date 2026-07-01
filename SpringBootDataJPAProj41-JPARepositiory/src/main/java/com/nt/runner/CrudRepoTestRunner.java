package com.nt.runner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Movie;
import com.nt.service.IMovieMgmtService;

@Component 
public class CrudRepoTestRunner implements CommandLineRunner {

	@Autowired
	private IMovieMgmtService service;

	@Override
	public void run(String... args) throws Exception {

//	 System.out.println("...DeleteAllByIdInBatch(-) for delete object operation.......");
//	 try {
//		 System.out.println(service.removeMoviesById(List.of(22)));
//	 }catch(Exception e) {  
//		 e.printStackTrace();
//	 }
    
//	try {	
//		List<Integer> ids=new ArrayList();
//		ids.add(22);
//		ids.add(null);
//		List<Integer> ids=Arrays.asList(17,null);
//		System.out.println(service.removeMoviesById(ids));  	
//	}catch(Exception e) {                                                        
//		e.printStackTrace();   
//	}
		
//		System.out.println("...findAll(Example,Sort)............");
//		
//		try {     
//		Movie movie=new Movie();
//		movie.setMid(17);movie.setMname("Jawan");
//		movie.setRating(4.2f);movie.setYear("2023");   
//		List<Movie> list=service.searchMoviesByMovie(movie,true, "mname");
//		list.forEach(System.out::println);
//		}catch(Exception e) {
//			e.printStackTrace();  
//		}           

		System.out.println("...find by id........");
		try {
			System.out.println("17 movie details::"+service.searchMovieById(17));
		}catch(Exception e) {
			e.printStackTrace();  
		}
		
	}//Runner
}  //class                  
         