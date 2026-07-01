package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import com.nt.entity.Movie;
import com.nt.service.IMovieMgmtService;

@Component 
public class CrudRepoTestRunner implements CommandLineRunner {

	@Autowired
	private IMovieMgmtService service;

	@Override
	public void run(String... args) throws Exception {
//	    System.out.println("........findAll(Sort sort)........");
//	    try {
//	    Iterable<Movie> it = service.displayMovieByOrder(true,"year", "mname"); // ✅ Corrected method name
//	    it.forEach(System.out::println);
//	    }catch(Exception e) {
//	    	e.printStackTrace();
//	    }
		    
	    System.out.println("........findAll(Sort sort)........");
	    try {
	     Page<Movie>page=service.generateReport(2, 3, true,"mname"); // ✅ Corrected method name
	     System.out.println("Page Number::"+page.getNumber());
	     System.out.println("Page Count::"+page.getTotalPages());
	     System.out.println("is it First page:: "+page.isFirst());
	     System.out.println("is it Last page:: "+page.isLast());
	     System.out.println(" Page size:: "+page.getSize());
	     System.out.println("Page Element counts:: "+page.getNumberOfElements());
	     if(!page.isEmpty()) {
	     List<Movie>list=page.getContent();
	    list.forEach(System.out::println);
	     }else {
	    	 System.out.println("No page found");  
	     }
	    }catch(Exception e) {
	    	e.printStackTrace();     
	    }  
	}
	
  
}
      