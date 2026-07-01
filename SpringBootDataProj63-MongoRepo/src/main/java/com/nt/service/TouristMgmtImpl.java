package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.nt.document.Tourist;
import com.nt.repo.ITouristRepo;

@Service("touristService")
public class TouristMgmtImpl implements ITouristMgmtService {
   
	@Autowired
	private ITouristRepo touristRepo;
	
	@Override
	public String registerTourist(Tourist tourist) {
		
		return "Document is saved with id values"+touristRepo.insert(tourist).getId();
	}

	@Override
	public List<Tourist> fetchAllTourist() {
		
		return touristRepo.findAll();
	}

	@Override
	public String saveTouristGroup(List<Tourist> tourist) {
		int count=touristRepo.saveAll(tourist).size();		
		return count+"Number of tourists are saved";
	}

	@Override
	public List<Tourist> fetchAllTourists(boolean asc, String... properties) {
		  Sort sort=Sort.by(asc?Direction.ASC:Direction.DESC, properties);
		return touristRepo.findAll(sort);
	}

	@Override
	public Optional<Tourist> fetchTouristById(String id) {
		 Optional<Tourist> opt=touristRepo.findById(id);
		return opt;
	}

	@Override
	public String modifyTouristById(String id, long contactNo) {
		Optional<Tourist> opt=touristRepo.findById(id); 
		if(opt.isPresent()) {
			Tourist tourist=opt.get();
			tourist.setContactNo(contactNo);
			return touristRepo.save(tourist).getId()+" is updated with new contact number";
			
		}
		else {
			return "Document is not found";
		}
	}

	@Override
	public String removeTouristById(String id) {
		Optional<Tourist> opt=touristRepo.findById(id);
		if(opt.isPresent()) {
			Tourist tourist=opt.get();
			touristRepo.delete(tourist);      
			return "Document is found and deleted";
		}
		else {
			return"Document is not found";
		}
	}

}
