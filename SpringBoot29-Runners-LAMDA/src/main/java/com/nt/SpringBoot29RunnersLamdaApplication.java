package com.nt;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Stream;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBoot29RunnersLamdaApplication {
     
	@Bean
	public CommandLineRunner createCLRunner() {
		/*//LAMDA Implementations for functional interface
		CommandLineRunner clr=(String ...args)->{
			 System.out.println("From commandLineRunner"+Arrays.toString(args));
		};
		return clr;
		*/
		

	/*//LAMDA Implementations for functional interface(Improvision)
	 	CommandLineRunner clr=(args)->System.out.println("From commandLineRunner"+Arrays.toString(args));
		return clr; */
	
		
		/* //LAMDA Implementations for functional interface
		CommandLineRunner clr=args->System.out.println("From commandLineRunner"+Arrays.toString(args));
		return clr;
	                    */
		
	 /* //LAMDA Implementations for functional interface with for each/enhance for loop
	  	CommandLineRunner clr=args->{
			System.out.println("Command Line Runner");
			for(String arg:args) {
				System.out.println(arg);
			}
		};
		return clr;
	          */
		
		/* //LAMDA Implementations for functional interface+Stream api+static method reference(Improvision)
		CommandLineRunner clr=args->Stream.of(args).forEach(System.out::println);
		System.out.println("Command Line Runner"); 
		return clr;
		*/
		
		
		//LAMDA Implementations for functional interface+Stream api+static method reference ( Single Line Improvision)
		return args->Stream.of(args).forEach(System.out::println);  
		
		
	}     
	
	public ApplicationRunner createAppRunner() {
		return aargs->{
			System.out.println("application runner");
			System.out.println("non option arg value"+aargs.getNonOptionArgs()); 
			System.out.println("option args names and values");
			Set<String> optionArgs=aargs.getOptionNames();
			optionArgs.forEach(name->{
				System.out.println(name);
				System.out.println(aargs.getOptionValues(name));
			});
			
					    
		};
	}
	
	public static void main(String[] args) {
		SpringApplication.run(SpringBoot29RunnersLamdaApplication.class, args);
	}

}
