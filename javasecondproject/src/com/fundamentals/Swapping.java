package com.fundamentals;

import java.util.Scanner;

public class Swapping {
	
	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a value");

		int a=sc.nextInt();
		System.out.println("enter b value");

		int b=sc.nextInt();
		System.out.println("values of a is :"+ a);
		System.out.println("values of b is :"+ b);
		int c=a;
        a=b;
        b=c;
        System.out.println("values of a is :"+ a);
		System.out.println("values of b is :"+ b);	
	}
}



