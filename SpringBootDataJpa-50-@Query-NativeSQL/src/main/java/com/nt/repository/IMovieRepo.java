package com.nt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.nt.model.Movie;

@Transactional
public interface IMovieRepo extends JpaRepository<Movie, Integer> {
    
    @Query(value="INSERT INTO MOVIE VALUES(?,?,?,?)",nativeQuery=true)
	public int registerMovie(int mid,String name,float rating,String year);	
        
    
    @Query(value = "SELECT SYSDATE()", nativeQuery = true)
 // or
 // @Query(value = "SELECT NOW()", nativeQuery = true)
    public String fetchSysDate();
    
    
    
    @Query(value="create table temp(col1 int(5))",nativeQuery=true)
    @Modifying
    public int createTempTable();
    
}
                  