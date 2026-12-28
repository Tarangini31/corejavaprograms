package com.fundamentals;

import java.util.Scanner;

public class Currency {

	public static void main(String[] args) {
		double convertedamount;
		System.out.println("enter amount");
		Scanner sc = new Scanner(System.in);
		int amount = sc.nextInt();
		System.out.println("enter a currency you want to convert into");
		String currency = sc.next().toUpperCase();
		switch (currency) {
		case "USD" -> {
			convertedamount = 83.50 * amount;
			System.out.println("convertedamount is " + convertedamount);
		}
		case "EUR" -> {
			convertedamount = 90.20 * amount;
			System.out.println("convertedamount is " + convertedamount);
		}
		case "GBP" -> {
			convertedamount = 105.80 * amount;
			System.out.println("convertedamount is " + convertedamount);
		}
		case "JPY" ->

			convertedamount = 0.55 * amount;
		default -> System.out.println("enter valid currency");

		}
		sc.close();
	}

}
