package com.nt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.model.Movie;

public interface IMovieRepo extends JpaRepository<Movie, Integer> {

	//Select mid,mname,rating,year from movie whrer movie name is ='Jawan'
	public List<Movie> findByMnameEquals(String name);
	//Select mid,mname,rating,year from movie whrer movie name is ='Jawan'
	public List<Movie> findByMnameIs(String name);
	//Select mid,mname,rating,year from movie whrer movie name is ='Jawan'
	public List<Movie> findBymname(String name);
	
	//Select mid,mname,rating,year from movie whrer mname like "S%";
	public Iterable<Movie> findByMnameStartingWith(String initChars);   
	
	//Select mid,mname,rating,year from movie whrer mname like "%N";
	public Iterable<Movie> findByMnameEndingWith(String initlastChars);
	
	//Select mid,mname,rating,year from movie whrer mname like "%ar" or "%a";
	public Iterable<Movie> findBymnameContaining(String chars);   
	
	//Select mid,mname,rating,year from movie whrer mname is equalIgnorecase;
	public Iterable<Movie> findBymnameEqualsIgnoreCase(String name); 
	
	//Select mid,mname,rating,year from movie whrer mname like "%R";
	//Select mid,mname,rating,year from movie whrer mname like "___";// like 3 letter movie 
	//Select mid,mname,rating,year from movie whrer mname like "R%";
	public Iterable<Movie> findBymnameLike(String chars);
	
	
	/* finder methods with more multiple properties based  conditions........*/
	//select mid,mname,rating, year from movie where mid>? and rating<?
	public Iterable<Movie> findByMidGreaterThanAndRatingLessThan(int startMid,float endRatings);
	
	
	public Iterable<Movie> findByMnameStartingWithOrRatingBetween(String mnameChars,
			                                                      float startRating,
			                                                       float endRating);
	
	
   
}
            