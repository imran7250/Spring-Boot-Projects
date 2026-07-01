package com.nt.beans;

import lombok.Data;

@Data  
public class JobDetails {

	private String desg;
	private String company;
	private Integer deptNo;
	public void setDesg(String desg) {
		this.desg = desg;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public void setDeptNo(Integer deptNo) {
		this.deptNo = deptNo;
	}
	@Override
	public String toString() {
		return "JobDetails [desg=" + desg + ", company=" + company + ", deptNo=" + deptNo + "]";
	}
}
