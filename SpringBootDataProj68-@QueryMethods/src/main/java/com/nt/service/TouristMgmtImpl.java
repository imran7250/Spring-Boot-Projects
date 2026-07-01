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
	public List<Tourist> fetchAllTouristByNativePlace(String nativePlace) {

		return touristRepo.getAllTouristsByNativePlace(nativePlace); 
	}

	@Override
	public List<Tourist> fetchAllTouristByNativePlaceAndAge(String nativePlace, int minAge) {
		return touristRepo.getAllTouristsByNativePlaceAndAge(nativePlace, minAge);
	}
	

	}


