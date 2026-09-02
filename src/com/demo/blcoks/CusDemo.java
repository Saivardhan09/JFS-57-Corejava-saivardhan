package com.demo.blcoks;

public class CusDemo {

	public static void main(String[] args) {
		
		Customer cus= new Customer(123, "keerthi");
		
		//cus.cusid(4567);
		System.out.println(cus.cusid()+" "+cus.cusName());
	}
}
