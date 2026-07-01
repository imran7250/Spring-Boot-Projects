package com.nt.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.nt.document.Tourist;

public interface ITouristRepo extends MongoRepository<Tourist, String> {
 
	//@Query(fields="{}",value="{nativePlace:?0}")//To select All field values
	@Query(value="{nativePlace:?0}")//To select All field values
	public List<Tourist> getAllTouristsByNativePlace(String nativePlace);
	
	@Query(value="{nativePlace:?0,age:{$gte:?1}}")//Apples and clause
	public List<Tourist> getAllTouristsByNativePlaceAndAge(String nativePlace,int minAge);
}
     