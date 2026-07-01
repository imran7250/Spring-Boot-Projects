package com.nt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sp_data_movie")
public class Movie {

    @Id
    private Integer mid;
    private String mname;
    private Double rating;
    private String year;

    // ✅ No-argument constructor is MANDATORY for Hibernate
    public Movie() {
        System.out.println("Movie :: 0-param constructor");
    }

    // Optional: All-args constructor
    public Movie(Integer mid, String mname, Double rating, String year) {
        this.mid = mid;
        this.mname = mname;
        this.rating = rating;
        this.year = year;
    }

    // Getters and Setters
    public Integer getMid() {
        return mid;
    }

    public void setMid(Integer mid) {
        this.mid = mid;
    }

    public String getMname() {
        return mname;
    }

    public void setMname(String mname) {
        this.mname = mname;
    }

    public Double getRating() {
        return rating;  
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    // toString() for debugging
    @Override
    public String toString() {
        return "Movie [mid=" + mid + ", mname=" + mname + ", rating=" + rating + ", year=" + year + "]";
    }
}
