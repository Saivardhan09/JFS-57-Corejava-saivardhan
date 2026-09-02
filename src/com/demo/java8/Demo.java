package com.demo.java8;



interface Caculator{
	public int add(int a,int b);
}
public class Demo {

	public static void main(String[] args) {
		
//		Caculator cat= new Caculator() {
//			
//			@Override
//			public int add(int a,int b)
//			{
//				return a+b;
//			}
//		};	
		Caculator ct=(a,b)->{return a+b;};
		System.out.println(ct.add(12, 12));
	}
}
