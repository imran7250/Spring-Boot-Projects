package com.nt.service;

import java.util.List;

import com.nt.model.Employee;

public interface IEmployeeMgmtService {
 
	public List<Employee> fetchEmpDetailsByDesgs(String desgs1,String desgs2,String desgs3) throws Exception;
}
