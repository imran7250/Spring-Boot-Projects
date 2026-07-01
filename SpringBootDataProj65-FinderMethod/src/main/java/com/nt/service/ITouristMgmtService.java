package com.nt.service;

import java.util.List;
import java.util.Optional;

import com.nt.document.Tourist;

public interface ITouristMgmtService {

	public List<Tourist> fetchTouristByNativePlaceAscOrder(String nativePlace);
	public Tourist fetchByTouristContactNo(long contactNo);

}
        

                