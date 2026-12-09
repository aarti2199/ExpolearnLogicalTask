package com.expolearn;

import java.util.Scanner;

public class CountAlphabets_Digits_SpecialCharacters {

//	Basic Level – String Programs: Count alphabets, digits, and special characters in a string.

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String : ");
		String str = sc.next();

		int countalpha = 0;
		int countDigits = 0;
		int countSpChar = 0;

		if (!str.isEmpty()) {

			for (int i = 0; i < str.length(); i++) {

				if ((str.charAt(i) >= 'A' && str.charAt(i) <= 'Z') || (str.charAt(i) >= 'a' && str.charAt(i) <= 'z')) {
					countalpha++;
				} else if (str.charAt(i) >= '0' && str.charAt(i) <= '9') {
					countDigits++;

				} else
					countSpChar++;

			}
			System.out.println("Total Count Of Alphabets : " + countalpha);
			System.out.println("Total Count Of Digits : " + countDigits);
			System.out.println("Total Count Of Special Characters : " + countSpChar);
		} else
			System.out.println("String is Empty.");

	}
}
