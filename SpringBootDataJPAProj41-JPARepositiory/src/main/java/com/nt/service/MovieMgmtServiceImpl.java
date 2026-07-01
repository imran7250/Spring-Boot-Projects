//serviceImpl class
package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.nt.entity.Movie;
import com.nt.repository.IMovieRepo;

@Service("movieService")
public class MovieMgmtServiceImpl implements IMovieMgmtService {

	@Autowired //Injects the dynamically generated proxy class  object       
	private IMovieRepo movieRepo;	//Has-A property
	
	@Override
	public String removeMoviesById(List<Integer> ids) {
		  List<Movie>list=movieRepo.findAllById(ids); 
		    long count=list.size();
		    if(ids.size()!=0 && ids.size()==count) {
		    	movieRepo.deleteAllByIdInBatch(ids);    
		     return count+"no of Record are deleted";
		    }else {
		    	return "no ids are given to delete or either all some ids are not available to delete";
		    }
		
	}

	@Override
	public List<Movie> searchMoviesByMovie(Movie movie, boolean asc, String... properties) {
	    Example example = Example.of(movie);
	    Sort sort=Sort.by(asc ? Direction.ASC : Direction.DESC,properties);
	    List<Movie>list=movieRepo.findAll(example,sort);
	    return list;
	}

	@Override
	public Movie searchMovieById(Integer id) {
		Movie movie=movieRepo.getById(id);
		if(movie==null) {
			throw new IllegalArgumentException("Givem movie is not Available");
		}
		else{
			return movie;
		}        
	}          
   
    


		
	}//class   



                                                                        