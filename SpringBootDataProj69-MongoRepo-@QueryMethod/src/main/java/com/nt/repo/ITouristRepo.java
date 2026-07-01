package com.nt.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.nt.document.Tourist;

public interface ITouristRepo extends MongoRepository<Tourist, String> {

	//=======using Regex=========================
	@Query(value="{nativePlace:{$regex:?0}}")
	public List<Tourist> getTouristByNativePlaceRegEx(String nativePlace);
	
	@Query(value="{}", sort="{touristName:1}")// 1 indicates Acceding Order -1 Indicates descending order
	public List<Tourist> getAllTouristSortedByName();
	
	@Query(value="{contactNo:null}",delete=true)
	public int deleteTouristsWithNoContactNumber();
	
	@Query(value="{isVaccinated:false}",exists=true)
	public boolean isTouristsExitsWithoutVaccination();

}
     