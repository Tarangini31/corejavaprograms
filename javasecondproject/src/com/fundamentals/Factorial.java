package com.fundamentals;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		System.out.println("enter a number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int factorial = fact(n);
		System.out.println(factorial);

	}

	static int fact(int n) {
		int fact = 1;
		for (int i = n; i >= 1; i--) {
			fact = fact * i;
		}
		return fact;
	}
}
