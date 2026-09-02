package com.demo.java8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MyComparator  { //implements Comaprator

//	@Override
//	public int compare(Integer i1, Integer i2) {
//
//		if (i1 < i2) {
//			return 1;
//		} else if (i1 > i2) {
//			return -1;
//		} else {
//			return 0;
//		}
//	}

	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList();
		al.add(45);
		al.add(27);
		al.add(90);
		al.add(37);
		al.add(43);
		al.add(74);
		
		System.out.println(al);
		
		//without lamda
		
//		Collections.sort(al, new MyComparator());
//		
//		System.out.println(al);
		
		//with lamda
		Comparator<Integer> c=(i1,i2)->(i1<i2)?1:(i1>i2)?-1:0;
         Collections.sort(al, c);
         System.out.println(al);
	}
}
