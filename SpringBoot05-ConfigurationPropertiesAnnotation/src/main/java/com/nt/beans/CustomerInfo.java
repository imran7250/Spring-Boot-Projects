package com.nt.beans;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Setter;



@Component("custInfo")
@ConfigurationProperties(prefix="cust.info")
@Setter           
public class CustomerInfo {
  // Spring bean properties        
	private String name;	
	private int age;	
	private String addrs;	             
	private float billAmt; 
	  
	public void setName(String name) {
		this.name = name;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setAddrs(String addrs) {
		this.addrs = addrs;   
	}

	public void setBillAmt(float billAmt) {
		this.billAmt = billAmt;   
	}

//	public String getName() {
//		return name;
//	}
//
//	public int getAge() {
//		return age;
//	}
//       
//	public String getAddrs() {
//		return addrs;
//	}
//
//	public float getBillAmt() {
//		return billAmt;
//	}   

	@Override
	public String toString() {
		return "CustomerInfo [name=" + name + ", age=" + age + ", addrs=" + addrs + ", billAmt=" + billAmt + "]";
	}
}
    