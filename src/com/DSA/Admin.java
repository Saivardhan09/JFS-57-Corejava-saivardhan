package com.DSA;


class Guest{
	public void read() {
		System.out.println("Guest will read the data...");	}
}

class Developer extends Guest{
	public void write() {
		System.out.println("Developer will write the data");
	}
}

public class Admin extends Developer {
	public void delete() {
		System.out.println("Admin will delete the data");
	}

	public static void main(String[] args) {
		
		Admin a = new Admin();
		a.read();
		a.write();
		a.delete();
		

	}

}
