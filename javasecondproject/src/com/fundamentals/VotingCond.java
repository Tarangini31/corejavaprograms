package com.fundamentals;

import java.util.Scanner;

public class VotingCond {

	public static void main(String[] args) {
		System.out.println("enter your age");
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();
		if(age>0 && age<100) {
		if (age >= 18) {
			if (age >= 60) {
				System.out.println("you are eligible for voting and you also qualify for senior citizen benifits");
			} else {
				System.out.println("you are eligible for voting");
			}
		} else {
			System.out.println("you are not eligible for voting");
		}
		}
		
		else {
			
			System.out.println("enter valid age");

		}
	}
}
