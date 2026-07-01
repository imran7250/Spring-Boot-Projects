package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.EmployeeInfo;
import com.nt.repo.EmployeeInfoRepo;

@Service("empService")
public class EmployeeMgmtServiceImpl implements IEmployeeMgmtService {
   
	@Autowired
	private EmployeeInfoRepo repo;
	@Override
	public String registerEmployee(EmployeeInfo info) {
	   
		return "Employee saved with id values"+repo.save(info).getEid()+"id values";
	}
	@Override
	public List<EmployeeInfo> getAllEmployeeInfo() {		
		return repo.findAll();
	}

}
