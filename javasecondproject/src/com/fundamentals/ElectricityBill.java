package com.fundamentals;

import java.util.Scanner;

public class ElectricityBill {
	static double costperunit;
	static double totalbill;
	static int units;
	static void bill() {
		totalbill = costperunit * units;
		System.out.println(totalbill);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number of units");
		units = sc.nextInt();
		if (units >= 0) {

			if (units >= 0 && units <= 50) {
				costperunit = 0.50;
				bill();
			} else if (units > 51 && units <= 150) {
				costperunit = 0.75;
				bill();
			} else if (units > 151 && units <= 250) {
				costperunit = 1.20;
				bill();
			} else {
				costperunit = 1.20;
				bill();
			}
		} else {
			System.out.println("enter valid units");
		}
	}
}



