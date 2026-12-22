package com.fundamentals;

import java.util.Scanner;

public class StundentGrading {

	public static void main(String[] args) {
		System.out.println("enter your marks");
		Scanner sc=new Scanner(System.in);
		int marks=sc.nextInt();
		if(marks>=0 && marks<=100) {
			if(marks>=90 && marks<=100)
			{
				System.out.println("Grade A");
			}
			else if(marks>=80 && marks<=89) {
				System.out.println("Grade B");
			}
			else if(marks>=70 && marks<=79) {
				System.out.println("Grade C");
			}
			else if(marks>=60 && marks<=69) {
				System.out.println("Grade D");
			}
			else {
				System.out.println("Sorry you are failed");
			}
		}
		else {
			System.out.println("enter valid marks");
		}
	}

}
