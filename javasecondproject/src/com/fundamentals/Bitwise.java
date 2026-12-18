package com.fundamentals;

import java.util.Scanner;

public class Bitwise {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value:");
		int a = sc.nextInt();
		System.out.println("enter b value:");
		int b = sc.nextInt();
		System.out.println("values of a and b are:" + a + " " + b);

		a = a ^ b;
		b = a ^ b;
		a = a ^ b;
		System.out.println("values of a and b are:" + a + " " +b);

	}

}



