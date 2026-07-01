package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.document.PersonInfo;
import com.nt.repo.IPersonInfoRepo;

@Service("personService")
public class PersonMgmtImpl implements IPersonInfoMgmtService {
   
	@Autowired
	private IPersonInfoRepo personRepo;

	@Override
	public String registerPerson(PersonInfo info) {
	
		return "Person is saved with :"+personRepo.save(info).getPid();
	}
	

	

	}


