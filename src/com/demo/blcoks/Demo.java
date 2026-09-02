package com.demo.blcoks;

public class Demo {
	{
		System.out.println("hooo yoo settingg haa..-6");
	}
	static {
		System.out.println("hey...i am static block-1");
	}
	static {
		System.out.println("hey...i am static block-2");
	}
	public Demo() {
         System.out.println("heyy..u forgot mee...hummm-3");
	}
	{
		System.out.println("hooo yoo settingg haa..-4");
	}
	public static void main(String[] args) {
		
		System.out.println("heyy i am main method-5");	
		Demo d= new Demo();
	}
}
