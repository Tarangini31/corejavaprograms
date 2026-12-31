package com.fundamentals;

import java.util.Scanner;

public class MultiTable {

	public static void main(String[] args) {

		System.out.println("enter a number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for (int i = 1; i <= 10; i++) {
			System.out.println(n + "*" + i + "=" + n * i);

		}

	}

}
