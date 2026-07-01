package com.nt.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="person_info_lob")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonInfo implements Serializable {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   
   private Integer pid;	
	@Column(length=20)
   private String pname;    
	
   private LocalDateTime dob;
   private boolean married;         
   
   @Lob
   private byte[] photo;
   @Lob
   private char[] resume;

}
