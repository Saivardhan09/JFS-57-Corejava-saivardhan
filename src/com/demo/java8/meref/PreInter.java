package com.demo.java8.meref;

import java.util.Date;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PreInter {
public static void main(String[] args) {
	
	       Predicate<Integer> p= x->x%2==0;
	      System.out.println(p.test(12)); 
	      System.out.println(p.test(67)); 
	      System.out.println(p.test(17)); 
	      System.out.println(p.test(18)); 
	      
	      String[] names= {"devasena","bahuablai","keer","kattapa","kalakeya","soma"};
	      
	      Predicate<String> p1=s->s.length()>6;
	      
	      for(String st:names)
	      {
	    	  if(p1.test(st))
	    	  {
	    		  System.out.println(st);
	    	  }
	      }
	       
	      //fUNCTION:INPUT,RETURNTYPE:perform some action produce some result
	      
	      Function<Integer,Integer> f1=i->i*i;
	      System.out.println(f1.apply(2));
	      System.out.println(f1.apply(12));
	      System.out.println(f1.apply(22));
	      System.out.println(f1.apply(32));
	      
	      //string,integer
	      Function<String,Integer> f2=s->s.length();
	      System.out.println(f2.apply("sathya"));
	      System.out.println(f2.apply("keerthi"));
	      System.out.println(f2.apply("ballla"));
	      //string--string
	          
	      Function<String,String> f3=str->str.toUpperCase();
	      System.out.println(f3.apply("devasena"));
	      System.out.println(f3.apply("kalakeya"));
	      System.out.println(f3.apply("rajamatha"));
	      
	      //Consumer:input--void :accept
	     Consumer<String> co= c->System.out.println(c);
	     co.accept("sathya");
	     co.accept("soma");
	     co.accept("prakash");
	     //Supplier:no input--output->get()
	     
	     Supplier<Date> s1=()->new Date();
	     System.out.println(s1.get());
	     
	     //otp
	    Supplier<String> s2= ()->{
	    	 
	    	 String otp="";
	    	 for(int i=0;i<6;i++)
	    	 {
	    		 otp=otp+(int)(Math.random()*10);
	    	 }
	    	 return otp;
	     };
	     
	     System.out.println(s2.get());
}
}
