package com.demo.dt;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.Year;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		
		LocalDate date=LocalDate.now();
		System.out.println(date);
		
		LocalDate tmrw=date.plusDays(1);
		
		System.out.println(tmrw);
		LocalDate nextweek=date.plusWeeks(1);
		System.out.println(nextweek);
		LocalDate nextMonth=date.plusMonths(1);
		System.out.println(nextMonth);
		
		System.out.println("year :"+date.getYear());
		System.out.println("MONTH :"+date.getMonth());
		System.out.println("DAY :"+date.getDayOfMonth());
		System.out.println("WEEK :"+date.getDayOfWeek());
		
		//tIME 
		LocalTime time=LocalTime.now();
		System.out.println(time);
		System.out.println("hours :"+time.getHour());
		System.out.println("mints :"+time.getMinute());
		System.out.println("seconds :"+time.getSecond());
		System.out.println("nano :"+time.getNano());
		
		//set date and time
		LocalDate sd=date.of(1994, 06, 04);
		System.out.println(sd);
		LocalTime st=time.of(12, 12, 12, 12);
		System.out.println(st);
		
		LocalDate dt=LocalDate.of(1989, 04, 05);
		
		DateTimeFormatter formattter=DateTimeFormatter.ofPattern("dd-MM-yyyy");
		
		System.out.println(formattter);
		
		String result=dt.format(formattter);
		System.out.println(result);
		
		//between
		LocalDate bdy=LocalDate.of(1994, 06, 04);
		LocalDate tdy=LocalDate.now();
		
		Period period=Period.between(bdy, tdy);
		System.out.println(period.getYears()+" "+period.getMonths()+" "+period.getDays());
		
		//zone
		ZonedDateTime india=ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
		System.out.println(india);
		
		ZonedDateTime usa=ZonedDateTime.now(ZoneId.of("America/New_York"));
		System.out.println(usa);
		
		LocalDateTime ldt= LocalDateTime.now();
		System.out.println(ldt);
		
		//year
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a Year Number :");
		int n=sc.nextInt();
		
		Year y=Year.of(n);
		if(y.isLeap())
		{
			System.out.println("leap year");
		}
		else {
			System.out.println("not leap");
		}
	}
}
