package com.nt.runner;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStream;
import java.io.Reader;
import java.time.LocalDateTime;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.PersonInfo;
import com.nt.service.IPersonInfoMgmtService;


@Component
public class LobsTestRunner implements CommandLineRunner {
   
	
    @Autowired	
	private IPersonInfoMgmtService service;
    
	@Override
	public void run(String... args) throws Exception {	
     Scanner sc=new Scanner(System.in);     

     System.out.println("Enter name");
     String name=sc.next();
     System.out.println("? Is married");
     boolean married=sc.nextBoolean();
     System.out.println("Enter photo path");
     String photoPath=sc.next();
     System.out.println("Enter Resume path");
     String resumePath=sc.next();
     
     //Create byte [] representing photo file content
     InputStream is=new FileInputStream(photoPath);
     byte[]photeContent=new byte[is.available()];
     photeContent=is.readAllBytes();
     
     //create char[] representing resume file content
     Reader reader=new FileReader(resumePath);
     File file=new File(resumePath);                                    
     char[]resumeContent=new char[(int)file.length()];
     reader.read(resumeContent);
     
     //Prepare Entity object with data
     PersonInfo info=new PersonInfo(-1, name, LocalDateTime.of(2003,10,8,8,30), married, photeContent, resumeContent);
     try {
    	 System.out.println(service.registerPerson(info));
     }
     catch(Exception e) {
    	 e.printStackTrace();
     }
     
     
	}
   
}
