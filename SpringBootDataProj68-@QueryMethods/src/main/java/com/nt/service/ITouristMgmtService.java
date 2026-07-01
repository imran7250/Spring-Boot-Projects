package com.nt.service;

import java.util.List;
import java.util.Optional;

import com.nt.document.Tourist;

public interface ITouristMgmtService {

  public List<Tourist> fetchAllTouristByNativePlace(String nativePlace);
  public List<Tourist> fetchAllTouristByNativePlaceAndAge(String nativePlace,int minAge);

}
        

                