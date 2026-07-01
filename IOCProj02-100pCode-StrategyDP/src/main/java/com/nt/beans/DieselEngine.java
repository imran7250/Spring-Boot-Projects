package com.nt.beans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("diesel")
//@Primary
public final class DieselEngine implements Engine {
   
	public DieselEngine() {
		System.out.println("DieselEngine::0-ParamConstructor");
	}
	@Override
	public void start() {
		 System.out.println("DieselEngine::Engine Started");
	}

	@Override    
	public void stop() {
		System.out.println("DieselEngine:: Engine Stoped");

	}

}
    