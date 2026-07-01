//serviceImpl class
package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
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
	public Iterable<Movie> displayMoviesByOrder(boolean asc, String... properties) {
	  Sort sort=Sort.by(asc?Direction.ASC:Direction.DESC,properties);
	  return movieRepo.findAll(sort);   
	}


	
	}//class   



                                                                        