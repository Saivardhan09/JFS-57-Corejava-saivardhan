package com.demo.blcoks;

public class Employee {

	private int empid;
	private String empname;
	private int empatm;
	private String empadd;
	
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public int getEmpatm() {
		return empatm;
	}
	public void setEmpatm(int empatm) {
		this.empatm = empatm;
	}
	public String getEmpadd() {
		return empadd;
	}
	public void setEmpadd(String empadd) {
		this.empadd = empadd;
	}
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	public Employee(int empid, String empname, int empatm, String empadd) {
		super();
		this.empid = empid;
		this.empname = empname;
		this.empatm = empatm;
		this.empadd = empadd;
	}
	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", empname=" + empname + ", empatm=" + empatm + ", empadd=" + empadd + "]";
	}
	
	
}
