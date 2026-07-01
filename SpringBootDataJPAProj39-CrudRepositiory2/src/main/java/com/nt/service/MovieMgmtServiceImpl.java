//serviceImpl class
package com.nt.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Movie;
import com.nt.repository.IMovieRepo;

@Service("movieService")
public class MovieMgmtServiceImpl implements IMovieMgmtService {

	@Autowired //Injects the dynamically generated proxy class  object       
	private IMovieRepo movieRepo;	//Has-A property
	
	@Override
	public String registerMovie(Movie movie) {
		System.out.println("InMemory proxy class name::"+movieRepo.getClass()+"........"+Arrays.toString(movieRepo.getClass().getInterfaces()));
		 //use rupo
		System.out.println("before saveing::"+movie);
		Movie movie1=movieRepo.save(movie);
		System.out.println("After saveing movie::"+movie1);
		return "Movie is registered with the id value"+movie1.getMid();    
	}

	@Override
	public long fetchMoviesCount() {
		System.out.println("InMemory proxy class name::"+movieRepo.getClass()+"........"+Arrays.toString(movieRepo.getClass().getInterfaces()));
		System.out.println("..................");
		System.out.println("Methods::"+Arrays.toString(movieRepo.getClass().getDeclaredMethods()));     
		return movieRepo.count();
	}

	@Override
	public boolean cheackMovieById(Integer mid) {
		
		return movieRepo.existsById(mid);
	}
                                   
	@Override
	public Iterable<Movie> fetchAllMovies() {
		// TODO Auto-generated method stub
		return movieRepo.findAll();
	}

	@Override
	public Iterable<Movie> fetchAllMoviesByIds(List<Integer> mids) {
		
		return movieRepo.findAllById(mids);
	}

	@Override
	public Movie fetchMoviesByIds(Integer mid) {
		Optional<Movie> opt=movieRepo.findById(mid);
		if(opt.isPresent()) {
			return opt.get();
		}else {
			throw new IllegalArgumentException("Record not found");
		}
		}
	
    
	public String groupMovieRegestration(List<Movie> moviesList) {
		Iterable<Movie> savedMovies=movieRepo.saveAll(moviesList);
		List<Integer> listIds=new ArrayList();
		
		if(savedMovies!=null && ((List<Movie>)savedMovies).size()>0) {
			savedMovies.forEach(m->{
			listIds.add(m.getMid());
			       });			
			}//if
		return listIds.toString()+"Movie are saved";
		}//method

	@Override
	public String groupMovieRegistration(List<Movie> moviesList) {
		Iterable<Movie> savedMovies=movieRepo.saveAll(moviesList);
		List<Integer> listIds=new ArrayList();
		
		if(savedMovies!=null && ((List<Movie>)savedMovies).size()>0) {
			savedMovies.forEach(m->{
			listIds.add(m.getMid());
			       });			
			}//if
		return listIds.toString()+"Movie are saved";
		}//method

	@Override
	public String updateMovieDetails(Integer mid, String mname,String year, Float newRating) {
		Optional<Movie>opt=movieRepo.findById(mid);
		if(opt.isPresent()) {
			Movie movie=opt.get();
			//movie.setMid(mid);
			movie.setMname(mname);
			movie.setYear(year);   
			movie.setRating(newRating);
			movieRepo.save(movie);//always calls merge(-) method to perform update operation........
			return mid+"movie Id movie is updated";
		}else {
			return "Movie Id movie is not Available";  
		}
	
	}
	

//	@Override
//	public String updateMovie(Movie movie) {
//		Optional<Movie> opt=movieRepo.findById(movie.getMid());
//        if(opt.isPresent()) {
//        	movieRepo.save(movie);
//        	return "movie is updated";
//        }else {
//        	return "movie is not found updated";     
//        }
//	}
	
	public String updateMovie(Movie movie) {
		movieRepo.save(movie);
		return "Movies updated";
	}

	@Override
	public String removeMovieById(Integer mid) {
	Movie movie=movieRepo.findById(mid).orElseThrow(()->new IllegalArgumentException("movie not found"));
	movieRepo.delete(movie);
	return "record deleted";
}   
	

	@Override
	public String removeMovie(Movie movie) {
		movieRepo.delete(movie);
		return "Record deleted";
	}

	@Override
	public String removeAllMovies() {
		long count=movieRepo.count();
		if(count != 0) {
			movieRepo.deleteAll();
		}
		return count+"no of records are deleted";   
	}

	@Override
	public String removeAllMoviesById(List<Integer> ids) {
    for(Integer id:ids) {
    	if(id==null) {
    		return "Given ids must not be null";
    	}
    }//for
    Iterable<Movie> it=movieRepo.findAllById(ids); 
    long count=((List<Movie>)it).size();
    if(ids.size()!=0 && ids.size()==count) {
    	movieRepo.deleteAllById(ids);    
     return ((List<Movie>) it).size()+"no of Record are deleted";
    }else {
    	return "no ids are given to delete or either all some ids are not available to delete";
    }
	   
		
	}
	
	
	  


	
	}//class   



                                                                        