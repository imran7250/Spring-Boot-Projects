package com.nt.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Person;
import com.nt.entity.PhoneNumber;
import com.nt.repo.PersonRepo;
import com.nt.repo.PhoneNumberRepo;

@Service
public class OneToManyMappingMgmtServiceImpl implements IOneToManyMappingMgmtService {
	
	@Autowired	
	private PersonRepo personRepo;
	@Autowired
	private PhoneNumberRepo phoneRepo;

	@Override
	public String saveDataUsingParent(Person person) {
		
		return personRepo.save(person).getPid()+"Person is saved";
	}

	@Override
	public void loadDataUsingParent() {
     List<Person> list=personRepo.findAll();
     list.forEach(per->{
      System.out.println("Parent::"+per);
      //get child's of each parent
      Set<PhoneNumber> childs=per.getPhonesinfo();
      childs.forEach(ch->{
    	  System.out.println("Child::"+ch);
      });
      
     });
		
	}//method

	@Override
	public String deleteParentAndItsChilds(int pid) {
	         //Load parent object
		Optional<Person> opt=personRepo.findById(pid);
		//Here along with parent object the associate child object will be loaded
		if(opt.isPresent()) {
			personRepo.delete(opt.get());//If we delete parent object...associated child object will be deleted
			return "person and his phoneNumber are deleted";
		}else {
		  return "Person is not found";	
		}
		
	}

	@Override
	public String deleteAllPhoneNumbersOfAPerson(int pid) {
        //Load parent object
	Optional<Person> opt=personRepo.findById(pid);
	if(opt.isPresent()) {
		//get child's of parent
		Set<PhoneNumber> childs=opt.get().getPhonesinfo();
//		childs.forEach(ph->{
//			phoneRepo.delete(ph);  
//		});
		phoneRepo.deleteAll(childs); 
		return "All childs(PhoneNumbers) of person are deleted";
	}else {
		return "Person not found";  
	}
		
	}


	
	

}//class
