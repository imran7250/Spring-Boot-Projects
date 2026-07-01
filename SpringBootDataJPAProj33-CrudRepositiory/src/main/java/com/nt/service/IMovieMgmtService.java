package com.nt.service;

import java.util.List;
import java.util.Optional;

import com.nt.entity.Movie;

public interface IMovieMgmtService {
	
 public String registerMovie(Movie movie);

public long fetchMoviesCount();
public boolean cheackMovieById(Integer mid);

public Iterable<Movie> fetchAllMovies();

public Iterable<Movie> fetchAllMoviesByIds(List<Integer>mids);

public Movie fetchMoviesByIds(Integer mid);

String groupMovieRegistration(List<Movie> moviesList);

public String updateMovieDetails(Integer mid,String mname,String year,Float newRating);

public String updateMovie(Movie movie);

public String removeMovieById(Integer mid);

public String removeMovie(Movie movie);    

public String removeAllMovies();

public String removeAllMoviesById(List<Integer> ids);   



}
     
