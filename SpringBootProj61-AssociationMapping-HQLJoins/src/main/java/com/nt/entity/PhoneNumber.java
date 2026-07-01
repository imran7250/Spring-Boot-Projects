//Child Class
package com.nt.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="AM_PHONENUMBER_DETAILS")
@Setter
@Getter
public class PhoneNumber implements Serializable {
  
	@Id
	@GeneratedValue
	private Integer regNo;
	private Long contactNo;
	@Column(length=20)
	private String numberType;
	@Column(length=20)
	private String provider;
	
	public PhoneNumber() {
      System.out.println("PhoneNumber::0-paramConstructor");       
	}
	
	//Taking property for FK column any DB Table is optional
	@Override
	public String toString() {
		return "PhoneNumber (child)[regNo=" + regNo + ", phoneNumber=" + contactNo + ", numberType=" + numberType
				+ ", provider=" + provider + "]";
	}
	
	                   
	
}
