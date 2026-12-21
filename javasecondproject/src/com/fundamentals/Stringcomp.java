package com.fundamentals;

import java.util.Scanner;

public class Stringcomp {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String a = "Java123";
		System.out.println("enter a string");
		String b = sc.next();
		if (a.equalsIgnoreCase(b) ) {
			System.out.println("Access granted");
		} else {

			System.out.println("Access denied");

		}
		

	}

}
