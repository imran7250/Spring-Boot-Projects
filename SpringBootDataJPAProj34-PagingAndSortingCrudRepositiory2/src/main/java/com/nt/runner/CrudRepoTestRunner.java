package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Movie;
import com.nt.service.IMovieMgmtService;

@Component 
public class CrudRepoTestRunner implements CommandLineRunner {

    @Autowired
    private IMovieMgmtService service;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(".....findAll(Sort sort)");
        Iterable<Movie> it = service.displayMoviesByOrder(true, "mname");
        it.forEach(System.out::println);
    }
}
                         