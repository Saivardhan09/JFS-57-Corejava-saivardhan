package com.DSA;

interface Employee{
	void work();
	static void CompanyName() {
		System.out.println("ABC COMPANY");
	}
}
class Developerr implements Employee{
	@Override
	public void work() {
		System.out.println("handling some bug");
	}
}

public class Company {

	public static void main(String[] args) {
		Developerr d = new Developerr();
		d.work();
		Employee.CompanyName();

	}

}
