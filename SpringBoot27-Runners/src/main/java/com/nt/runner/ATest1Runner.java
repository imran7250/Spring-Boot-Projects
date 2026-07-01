package com.nt.runner;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(-30)
public class ATest1Runner implements ApplicationRunner {

	@Override
	public void run(ApplicationArguments args) throws Exception {
		System.out.println("ATest1Runner.run()");
		System.out.println("Non-option arg value"+args.getNonOptionArgs());
		
		System.out.println("option args names and values");
		for(String name:args.getOptionNames()) {
			System.out.println(name+"-->"+args.getOptionValues(name));
		} 
		
	}
    
}
  