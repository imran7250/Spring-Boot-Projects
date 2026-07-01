package com.nt.runner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.nt.SpringBootDataJpaProj33CrudRepositoryApplication;
import com.nt.SpringBootDataJpaProj39CrudRepositoryApplication;
import com.nt.entity.Movie;
import com.nt.service.IMovieMgmtService;

@Component 
public class CrudRepoTestRunner implements CommandLineRunner {

    private final SpringBootDataJpaProj39CrudRepositoryApplication springBootDataJpaProj33CrudRepositoryApplication;

	@Autowired
	private IMovieMgmtService service;

	private SpringBootDataJpaProj39CrudRepositoryApplication springBootDataJpaProj39CrudRepositoryApplication;

    CrudRepoTestRunner(SpringBootDataJpaProj39CrudRepositoryApplication springBootDataJpaProj39CrudRepositoryApplication) {
        this.springBootDataJpaProj39CrudRepositoryApplication = springBootDataJpaProj39CrudRepositoryApplication;
    }
	@Override
	public void run(String... args) throws Exception {

	}//run method   

}//class
