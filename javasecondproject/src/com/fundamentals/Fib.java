package com.fundamentals;

import java.util.Scanner;

public class Fib {

	public static void main(String[] args) {
		System.out.println("enter a number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int n1=0;
		int n2=1;
		System.out.print(n1 +" "+n2);
		for(int i=0;i<n-2;i++) {
			int n3=n1+n2;
			System.out.print(" " + n3);
			n1=n2;
			n2=n3;	
		}

	}

}
