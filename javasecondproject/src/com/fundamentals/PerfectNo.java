package com.fundamentals;

import java.util.Scanner;

public class PerfectNo {

	public static void main(String[] args) {
		System.out.println("enter a number");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		boolean flag = perfect(n);
		if (flag) {
			System.out.println("Given number is perfect");
		} else {
			System.out.println("Given number is not perfect");

		}
	}

	static boolean perfect(int n) {
		boolean status;
		int sum = 0;
		for (int i = 1; i <= n/2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}
		System.out.println(sum);
		if (sum == n) {
			status = true;
		}
		else {
			status=false;
		}
		return status;
	}
}
