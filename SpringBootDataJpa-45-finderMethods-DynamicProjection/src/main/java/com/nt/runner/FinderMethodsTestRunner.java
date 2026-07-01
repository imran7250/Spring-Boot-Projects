package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.model.Movie;
import com.nt.repository.IMovieRepo;
   
@Component
public class FinderMethodsTestRunner implements CommandLineRunner {
   
	@Autowired
	private IMovieRepo repo;// IMemory proxy class object of our Repository(I) will be injected
	@Override
	public void run(String... args) throws Exception {
     
//	  Iterable<ResultView1> list=repo.findByMnameIn(List.of("Jawan","K.G.F"),
//			                                                 ResultView1.class);
//	  list.forEach(v1->{System.out.println(v1.getMid()+"  "+v1.getMname());});
//	  
//	  System.out.println(".........................");
//	  repo.findByMnameIn(List.of("Jawan","K.G.F"),
//			              ResultView2.class).forEach(v2->{System.out.println(v2.getMid()+"  "+v2.getMname()+"  "+v2.getRating());});
//	  
//	  System.out.println("...........................");
//	  repo.findByMnameIn(List.of("Jawan","K.G.F"),
//			                       ResultView3.class).forEach(v3->{System.out.println(v3.getRating());});
//	  
		
		Movie movie=new Movie();    
		movie.setMname("Nasib");
//	    movie.setRating(4.2f);   
//		movie.setYear("2014");   
		movie.setMid(26);   
		System.out.println(repo.save(movie).getMid()+"object is saved");   
	}    
                        
} 
            