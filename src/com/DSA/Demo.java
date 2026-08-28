package com.DSA;

interface A {
	void m1();
	public default void sleeping() {
		System.out.println("sleeping with dreamzzz");
		}

}
public class Demo implements A{
	public void m1() {
		System.out.println("eating in the class");
	}
	public void sleeping() {
		System.out.println("sleeping with dreams along with eating");
	}
	public static void main(String args[]) {
		Demo d = new Demo();
		d.m1();
		d.sleeping();
	}
}
