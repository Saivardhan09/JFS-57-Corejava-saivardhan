package com.DSA;



class Animal{
	public void barks() {
		System.out.println("");	}
}

class lion extends Animal{
	public void write() {
		System.out.println("Developer will write the data");
	}
}

public class cub extends lion {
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
