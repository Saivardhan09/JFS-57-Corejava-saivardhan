package com.DSA;

interface mom{
	default void sleep() {
		System.out.println("sleep left direction");
	}
}
interface dad{
	default void sleep() {
		System.out.println("sleep right direction");
	}
}

public class Baby implements mom,dad{
	@Override
	public void sleep() {
		System.out.println("i can sleep on my own");
		mom.super.sleep();
		dad.super.sleep();
	}
	public static void main(String args[]) {
		Baby b = new Baby();
		b.sleep();
	}

}
