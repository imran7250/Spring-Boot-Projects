package com.nt.service;

import java.util.List;
import java.util.Optional;

import com.nt.document.Tourist;

public interface ITouristMgmtService {

	public String registerTourist(Tourist tourist);
	public List<Tourist> fetchAllTourist();
	public String saveTouristGroup(List<Tourist>tourist);
	public List<Tourist> fetchAllTourists(boolean asc,String...properties);
	public Optional<Tourist> fetchTouristById(String id);
	public String modifyTouristById(String id,long contactNo);
	public String removeTouristById(String id);
}
        

                