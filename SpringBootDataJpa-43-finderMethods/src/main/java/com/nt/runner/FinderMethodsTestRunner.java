package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.repository.IMovieRepo;
   
@Component
public class FinderMethodsTestRunner implements CommandLineRunner {
   
	@Autowired
	private IMovieRepo repo;// IMemory proxy class object of our Repository(I) will be injected
	@Override
	public void run(String... args) throws Exception {
       /*
        //=======finder methods=================
		repo.findByMnameEquals("Jawan").forEach(System.out::println);
		System.out.println("..................................................");
		repo. findByMnameIs("Pushpa").forEach(System.out::println);
		
		System.out.println("..................................................");
		repo. findBymname("Spride-Man").forEach(System.out::println);
	
		System.out.println("..................................................");
		repo. findByMnameStartingWith("K").forEach(System.out::println);
		
		System.out.println("..................................................");	
		repo. findByMnameEndingWith("r").forEach(System.out::println);  
		
		System.out.println("..................................................");	
		repo. findBymnameContaining("a").forEach(System.out::println);  
		
		System.out.println("..................................................");	
		repo.  findBymnameEqualsIgnoreCase("lar").forEach(System.out::println);  
		 
		
		System.out.println("..................................................");	
		repo.  findBymnameLike("Sa%").forEach(System.out::println);    
		
		
		System.out.println("..................................................");	
		repo.  findBymnameLike("_____").forEach(System.out::println);      
		 
		 */
		System.out.println("========finder methods with multiple properties based conditions==========");
		//repo.findByMidGreaterThanAndRatingLessThan(18, 4.2f).forEach(System.out::println);
		
		System.out.println("...................................");
		repo.findByMnameStartingWithOrRatingBetween("J", 4f, 5.4f).forEach(System.out::println);
		
	}    
                        
} 
         