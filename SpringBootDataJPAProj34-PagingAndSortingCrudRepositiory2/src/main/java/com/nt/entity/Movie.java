package com.nt.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NonNull;

@Data  
@Entity
//@Table(name="MOVIE")
@Table(name="Sp_DATA_MOVIE")
public class Movie implements Serializable {
	 private static final long serialVersionUID = 1L;

	private static final String Mid = null;
	 
    @Id
    @Column(name="MID")
    @GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer mid;
    @Column(name="MNAME",length=20)
    @NonNull   
	private String mname;
    @Column(name="YEAR",length=20)               
    @NonNull
	private String year;
    @Column(name="RATING")   
    @NonNull    
	private float rating;
     
    

//	
	public Movie(String string, String string2, float f) {
		super();
		this.mid = mid;
		this.mname = mname;   
		this.year = year;
		this.rating = rating;
	}
	//Setters
//	public void setMid(Integer mid) {
//		this.mid = mid;     
//	}
//	public void setMname(String mname) {
//		this.mname = mname;
//	}                                                                               
//	public void setYear(String year) {
//		this.year = year;
//	}
//	public void setRating(float rating) {
//		this.rating = rating;
//	}
	
	
	
//	//Getters
//	public Integer getMid() {
//		return mid;
//	}
//	
//	public String getMname() {
//		return mname;    
//	}
//	public String getYear() {
//		return year;
//	}
//	public float getRating() {
//		return rating;
//	}
//	
//	
//	@Override
//	public String toString() {
//		return "Movie [mid=" + mid + ", mname=" + mname + ", year=" + year + ", rating=" + rating + "]";
//	}
//
//	
	    
    
    
    
    
}
