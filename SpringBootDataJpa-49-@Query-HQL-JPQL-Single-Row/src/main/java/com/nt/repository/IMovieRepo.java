package com.nt.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nt.model.Movie;


public interface IMovieRepo extends JpaRepository<Movie, Integer> {

	//==============Entity Queries(all column values)==================
	
//	@Query("from Movie where mid>=?1 and mid<=?2")    
//	public List<Movie> searchMoviesByIdRange(int start, int end);
	
	
//	@Query("SELECT m FROM Movie m WHERE m.mid BETWEEN :start AND :end")
//	List<Movie> searchMoviesByIdRange(@Param("start") int start, @Param("end") int end);
	
//	@Query("From Movie as m where m.mid>=?1 and m.mid<=?2")
//	public List<Movie> searchMoviesByIdRange(int start, int end);

//	@Query("From Movie where mid>=:min and mid<=:max")
//	public List<Movie> searchMoviesByIdRange(@Param("min") int start,@Param("max")int end);   

	@Query("From Movie where mid>=:min and mid<=:max")//Entity query...
	public List<Movie> searchMoviesByIdRange(int min,int max);
	
	@Query("From Movie where mname In(:name1,:name2,:name3) order by mname asc")//Taking array/var-args/collection params
	                                                                         //for multiple named params or positional params are not allowed
	public List <Movie> searchMoviesByMnames(String name1,String name2,String name3); 
	
	@Query("From Movie where mname In(?1,?2,?3) order by mname asc")
	public List <Movie> searchMoviesByMnames1(String name1,String name2,String name3); 
	
	//========Scalar Queryes(specific multiple column values)====================
	
	@Query("Select mid,mname,year From Movie where rating>=:rat and year In(:y1,:y2,:y3)")
	public List<Object[]> fetchMovieDetailsByRatingAndYear(float rat,String y1,String y2,String y3);
	
	//========Scalar Queryes(specific single column values)====================
	@Query("select mname from Movie  where year>=:start and year<=:end order by mname desc ")
	public List<Movie> fetchMovieByYearRange(String start,String end);
	
	
	//=======================Single Row Entity Query===========================================
	@Query("From Movie  where mname=:name ")
	public Movie fetchMovieDataByMname(String name);      
	
	//Single Row Scalar query giving specific multiple column values
	  @Query("Select mid,mname,year from Movie where mname=:name")
	  public Object fetchMoviePartialDataByMname(String name);
	  
	  // Single Row Scalar query giving specific single column values
      @Query("select year from Movie where  mname=:name")  
      public String fetchMovieSingleDataByMname(String name);
      
      
      //Excuting Single Aggregate function..............
      @Query("select max(rating) from Movie")
      public float fetchMaxRatingMovie();
      
      
      @Query("select max(rating),min(rating),count(*),sum(year) from Movie")     
      public Object fetchAggregateDataOnMovies();   
      
      //Excuting subqueries
      @Query("select from Movie where rating=(select max(rating)from Movie)")  
      public List<Movie> fetchMaxRatingMovies();  
      
}
            