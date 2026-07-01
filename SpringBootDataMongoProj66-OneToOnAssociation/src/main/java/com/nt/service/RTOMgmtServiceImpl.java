package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.document.DrivingLicense;
import com.nt.document.Person;
import com.nt.repository.IDrivingLicenseRepo;
import com.nt.repository.IPersonRepo;


@Service("rtoService")
public class RTOMgmtServiceImpl implements IRTOMgmtService {
    @Autowired
	private IDrivingLicenseRepo licenserepo;
	@Autowired
	private IPersonRepo personrepo;
	@Override
	public String registerPersonWithDrivingLicense(Person person) {
		
		return "Person with DrivingLicense is Saved with id value::"+personrepo.save(person).getId();
	}

	@Override
	public List<Person> fetchAllPersonDetails() {
	        
		return personrepo.findAll();
	}

	@Override
	public String registerLicenseWithPerson(DrivingLicense license) {
		
		return "Person with Driving License is saved with id value:"+licenserepo.save(license).getLid();
	}

	@Override
	public List<DrivingLicense> fetchAllLicenseDetails() {
		
		return licenserepo.findAll();
	}

}
