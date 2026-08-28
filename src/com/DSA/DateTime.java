package com.DSA;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class DateTime {

	public static void main(String[] args) {
		LocalDate date = LocalDate.now();
		System.out.println(date);
		LocalDate tmr = date.plusDays(1);
		System.out.println(tmr);
		LocalDate nextweek = date.plusWeeks(1);
		LocalDate nextMonth = date.plusMonths(1);
		LocalDate nextYear = date.plusYears(1);
		System.out.println(nextweek);
		System.out.println(nextMonth);
		System.out.println(nextYear);
		
		System.out.println("Date: " + date);

	    System.out.println("Year: " + date.getYear());
	    System.out.println("Month: " + date.getMonth());
	    System.out.println("Month Value: " + date.getMonthValue());
	    System.out.println("Day: " + date.getDayOfMonth());
	    System.out.println("Day Name: " + date.getDayOfWeek());
	    
	    
	    LocalTime time = LocalTime.now();

        System.out.println(time);
        
        System.out.println("Hour: " + time.getHour());
        System.out.println("Minute: " + time.getMinute());
        System.out.println("Second: " + time.getSecond());
        System.out.println("Nano: " + time.getNano());
        
        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println(dateTime);
        
        LocalDate date1 = LocalDate.of(2004, 4, 9);
        System.out.println(date1);
        
        LocalTime time1 = LocalTime.of(10, 30, 45);
        System.out.println(time1);
       
		
		

	}

}
