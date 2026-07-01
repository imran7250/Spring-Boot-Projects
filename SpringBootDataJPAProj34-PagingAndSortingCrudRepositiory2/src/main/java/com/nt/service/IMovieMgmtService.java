package com.nt.service;

import java.util.List;
import java.util.Optional;

import com.nt.entity.Movie;

public interface IMovieMgmtService {
	//One method can have only one var arg param that to last param of the method
	//var args are internally Arrays..........
public Iterable<Movie> displayMoviesByOrder(boolean asc,String... properties);

}
     
