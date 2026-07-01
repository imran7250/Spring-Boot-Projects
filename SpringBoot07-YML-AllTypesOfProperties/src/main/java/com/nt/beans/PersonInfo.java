package com.nt.beans;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component("pinfo")
@ConfigurationProperties(prefix="per.info")
public class PersonInfo {
	//Simple/Wrapper type
	private Integer pid;
	private String pname;
	//Array type
	private String[] favColors;
	//List collection types
	private List<String> studies;
	//set collection type
	private Set<Long> phoneNumbers;
	//Map collection types
	private Map<String,Object> idDetails;
	
	//HAS-A type (Composition)
	private JobDetails jobinfo;
	
	
	//Setters Method
	
 public void setPid(Integer pid) {
		this.pid = pid;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public void setFavColors(String[] favColors) {
		this.favColors = favColors;
	}

	public void setStudies(List<String> studies) {
		this.studies = studies;
	}

	public void setPhoneNumbers(Set<Long> phoneNumbers) {
		this.phoneNumbers = phoneNumbers;
	}

	public void setIdDetails(Map<String, Object> idDetails) {
		this.idDetails = idDetails;     
	}

	public void setJobinfo(JobDetails jobinfo) {
		this.jobinfo = jobinfo;
	}

	@Override
	public String toString() {
		return "PersonInfo [pid=" + pid + ", pname=" + pname + ", favColors=" + Arrays.toString(favColors)
				+ ", studies=" + studies + ", phoneNumbers=" + phoneNumbers + ", idDetails=" + idDetails + ", jobinfo="
				+ jobinfo + "]";
	}
    
	
	
}    
