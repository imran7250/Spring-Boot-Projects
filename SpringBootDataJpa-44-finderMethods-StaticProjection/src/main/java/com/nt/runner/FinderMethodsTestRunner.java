package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.repository.IMovieRepo;
import com.nt.view.ResultView;
   
@Component
public class FinderMethodsTestRunner implements CommandLineRunner {
   
	@Autowired
	private IMovieRepo repo;// IMemory proxy class object of our Repository(I) will be injected
	@Override
	public void run(String... args) throws Exception {
       
		System.out.println("Repository implementation class object"+repo.getClass());
		Iterable<ResultView> it=repo.findByMidGreaterThanEqualAndMidLessThanEqual(18, 22);
		it.forEach(view->{
		   System.out.println("Dynamic model class name::"+view.getClass());
		   System.out.println(view.getMid()+" "+view.getMname());
		});
	}    
                        
} 
            