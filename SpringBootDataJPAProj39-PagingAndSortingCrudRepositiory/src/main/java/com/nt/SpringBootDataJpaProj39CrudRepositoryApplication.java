package com.nt;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;   
import org.springframework.context.annotation.Bean;

import com.nt.entity.Movie;
import com.nt.service.IMovieMgmtService;

@SpringBootApplication
public class SpringBootDataJpaProj39CrudRepositoryApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringBootDataJpaProj39CrudRepositoryApplication.class, args);
    }
          

}
                                                        