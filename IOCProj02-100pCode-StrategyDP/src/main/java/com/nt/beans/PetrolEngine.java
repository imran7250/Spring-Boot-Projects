package com.nt.beans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("petrol")
//@Primary  
public final class PetrolEngine implements Engine {
 
	public PetrolEngine() {
		System.out.println("PetrolEngine::0-ParamConstructor()");
	}
	@Override
	public void start() {
		 System.out.println("PetrolEngine::Engine Started at ");
	}  

	@Override
	public void stop() {
		System.out.println("PetrolEngine:: Engine Stoped at");  

	}

}
    