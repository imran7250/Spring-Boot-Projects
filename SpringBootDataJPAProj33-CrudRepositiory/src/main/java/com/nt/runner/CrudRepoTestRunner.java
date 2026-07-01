package com.nt.runner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.nt.SpringBootDataJpaProj33CrudRepositoryApplication;
import com.nt.entity.Movie;
import com.nt.service.IMovieMgmtService;

@Component 
public class CrudRepoTestRunner implements CommandLineRunner {

    private final SpringBootDataJpaProj33CrudRepositoryApplication springBootDataJpaProj33CrudRepositoryApplication;

	@Autowired
	private IMovieMgmtService service;

    CrudRepoTestRunner(SpringBootDataJpaProj33CrudRepositoryApplication springBootDataJpaProj33CrudRepositoryApplication) {
        this.springBootDataJpaProj33CrudRepositoryApplication = springBootDataJpaProj33CrudRepositoryApplication;
    }
	@Override
	public void run(String... args) throws Exception {
		 
//      //invoke  business method
//		Movie movie=new Movie();
//		movie.setMname("RRR");
//		movie.setRating(7.8f);
//		movie.setYear("2022");  
//		                              
//		try {   
//			System.out.println(service.registerMovie(movie));
//	       
//		}catch(Exception e) {     
//			e.printStackTrace();
//		}
		
//		System.out.println(".............");
//		try {
//			System.out.println("records count::"+service.fetchMoviesCount());
//		}catch(Exception e) {
//			e.printStackTrace();  
//		}
//		
//		System.out.println(".............");
//		try {
//			System.out.println("Is 2 mid movie is available::"+service.cheackMovieById(2));   
//		}catch(Exception e) {
//			e.printStackTrace();  
//		}
		    
//		System.out.println("...........For find all method.............");
//		try {
//			Iterable <Movie> list=service.fetchAllMovies();
//			for(Movie movie:list) { //Enhanced for loop
//				System.out.println(movie);
//			}
//			System.out.println("................");
//			list.forEach(movie->{//forEach method
//				 System.out.println(movie);
//			});	    
//				
//			System.out.println(".............");
//			list.forEach(movie->System.out.println(movie));//for Each() method
//			
//			System.out.println("......................");
//			list.forEach(System.out::println);      //for Each() method+Static method reference              
//			
//			System.out.println(".............");
//			Arrays.asList(list).stream().forEach(System.out::println);//forEach method+Streaming api+static method reference
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
	
//		System.out.println("...........For findAllById(-)method.............");
//		try {
//			List<Integer>IdsList=new ArrayList();
//			IdsList.add(189);IdsList.add(1);
//			System.out.println("Movies are::"+service.fetchAllMoviesByIds(IdsList));   
//			System.out.println("....................");
//			System.out.println("Movies are::"+service.fetchAllMoviesByIds(List.of(189,1)));//From java 9 onwards
//			System.out.println("....................");
//			System.out.println("Movies are::"+service.fetchAllMoviesByIds(Arrays.asList(189,1)));
//			
//		}catch(Exception e) {
//			e.printStackTrace();
//		}  
		
//		System.out.println("...........For findMovieById(-)method.............");
//	    try {
//	       System.out.println("find by 1::"+service.fetchMoviesByIds(1)); 	
//	    }catch(Exception e) {
//	    	e.printStackTrace(); 
//	    	System.out.println(e.getMessage());  
//	    }
		
//		System.out.println(".....for Save all method.............");
//		try {
//			String result=service.groupMovieRegistration(List.of(new Movie("Jawan","2023",4.2f),
//					                                              new Movie("Spride-Man","2002",4.7f),
//					                                              new Movie("Pushpa","2021",4.0f)
//					
//					                                                        ));
//			System.out.println(result);
//		}catch(Exception e) {
//			e.printStackTrace();   
//		}
//		
//		System.out.println("..........save(-) method for object update operation..........");
//		try {
//			String result=service.updateMovieDetails(8,"Hit", "2025", 6.4f);
//			System.out.println(result);
//		}
//		catch(Exception e) {    
//			e.printStackTrace();             
//		}
		
//		System.out.println("..........save(-) method for object update operation..........");
//		try {
//			Movie movie=new Movie("Saiyaara","2025",2.0f);
//			movie.setMid(9);
//			String result=service.updateMovie( movie);
//			System.out.println(result);
//		}
//		catch(Exception e) {
//			e.printStackTrace();             
//		}    
//		
//	
		
//		System.out.println("........DeleteById for delete object operations.............");
//		
//		try {
//			System.out.println(service.removeMovieById(14));      
//		}catch(Exception e) {
//			e.printStackTrace();
//		} 

//		
//		System.out.println(".....Delete(-) method of  delete object operations.........");
//		try {
//			Movie movie=new Movie();
//			movie.setMid(9);
//			System.out.println(service.removeMovie(movie));
//		}catch(Exception e) {
//			e.printStackTrace();   
//		}
		    
		
//		System.out.println("...deleltAll(-) movies for delete object operations");
//		try {
//			System.out.println(service.removeAllMovies());
//		}catch(Exception e) {    
//			e.printStackTrace();        
//		}
		
		
		System.out.println("......for deleteAllById(-) for deleteing all object operations.......");
		try {
			System.out.println(service.removeAllMoviesById(List.of(14,15,16,28)));  
		}catch(Exception e) {
			e.printStackTrace();  
		}
	}//run method   

}//class
