package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nt.model.Employee;
import com.nt.service.IEmployeeMgmtService;

@Controller("controller")
public class PayrollSystemController {
	
 @Autowired	
 private IEmployeeMgmtService service;
   
 public PayrollSystemController() {
	System.out.println("PayrollSystemController::0-paramConstructor");
} 
 
 public List<Employee> showEmpsDetailsByDesgs(String desgs1,String desgs2,String desgs3) throws Exception{
	// use servie
	 List<Employee> listEmps=service.fetchEmpDetailsByDesgs(desgs1, desgs2, desgs3);
	 return listEmps;
 }
 
 
}
