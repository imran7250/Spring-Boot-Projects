package com.nt.test;

import java.util.Date;

import com.nt.comp.Employee;
import com.nt.comp.Student;

public class App {
	
	public <T> T showDetails(Class<T> clazz)throws Exception{
		return (T) clazz.getDeclaredConstructor(new Class[] {}).newInstance();   
	}
    public static void main(String[] args)throws Exception {   
       App app=new App();
       System.out.println("...........Student..................");
       Student st=app.showDetails(Student.class);
       System.out.println((st));                                      
       System.out.println("........Employee...........");
       Employee emp=app.showDetails(Employee.class);
       System.out.println((emp));
       System.out.println("............Date.......");
       Date date=app.showDetails(Date.class);
       System.out.println((date)); 
    }
}
               