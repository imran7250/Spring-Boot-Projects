package com.nt.service;

import java.util.List;
import java.util.Optional;

import com.nt.document.Tourist;

public interface ITouristMgmtService {

public List<Tourist> fetchTouristByNativePlaceRegEx(String nativePlace);

public List<Tourist> fetchTouristSortedByName();
public int deleteTouristsWithNoContactNumber();
public boolean isThereTouristsWithOutVaccination();

}
        

                