package com.fundamentals;

import java.util.Scanner;

public class BitwiseEvenOdd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int num = sc.nextInt();
		String result = ((num & 1) == 1) ? "odd" : "even";
		System.out.println(result);
		System.out.println("enter a string");

	}
}
