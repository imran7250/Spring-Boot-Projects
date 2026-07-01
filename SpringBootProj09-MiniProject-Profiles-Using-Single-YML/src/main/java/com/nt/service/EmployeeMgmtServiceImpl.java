package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.dao.IEmployeeDAO;
import com.nt.model.Employee;

@Service("empService")
public class EmployeeMgmtServiceImpl implements IEmployeeMgmtService {
   
	@Autowired
	private IEmployeeDAO dao;
	
	public EmployeeMgmtServiceImpl() {
		System.out.println("EmployeeMgmtServiceImpl::0-paramconstructor");
	}
	
	@Override
	public List<Employee> fetchEmpDetailsByDesgs(String desgs1, String desgs2, String desgs3) throws Exception {
		// use DAO
		List<Employee> listEmps=dao.getEmpsByDesgs(desgs1, desgs2, desgs3);
		return listEmps;
	}

}
