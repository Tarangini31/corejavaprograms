package com.fundamentals;

import java.util.Scanner;

public class LeapYearNestedIf {

	public static void main(String[] args) {
		System.out.println("enter the year");
		Scanner sc = new Scanner(System.in);
		int year=sc.nextInt();
		if(year%4==0) {
		 if(year%100!=0){
			 System.out.println("its a leap year");
		 }
		 else {
			 System.out.println("its not a leap year"); 
		 }
		}
		 
		 else if(year%400==0) {
			 System.out.println("it is a leap year");
		 }
		 else {
			 System.out.println("its not a leap year"); 
 
		 }
		
		 }
		 
	}


