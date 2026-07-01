//serviceImpl class
package com.nt.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.nt.entity.Movie;
import com.nt.repository.IMovieRepo;

@Service("movieService")
public class MovieMgmtServiceImpl implements IMovieMgmtService {

	@Autowired //Injects the dynamically generated proxy class  object       
	private IMovieRepo movieRepo;	//Has-A property

	@Override
	public Iterable<Movie> displayMovieByOrder(boolean asc, String... properties) {
		    
		Sort sort=Sort.by(asc?Direction.ASC:Direction.DESC,properties);
		return movieRepo.findAll(sort);
	}

	@Override
	public Page<Movie> generateReport(int pageNo, int pageSize, boolean asc, String... properties) {
	//create pageble object
		Pageable pageable=PageRequest.of(pageNo,pageSize,Sort.by(asc?Direction.ASC:Direction.DESC,properties));
		//get requested page records
		Page<Movie> page=movieRepo.findAll(pageable);
		return page;
	}
	
	
	
	
	}//class   



                                                                        