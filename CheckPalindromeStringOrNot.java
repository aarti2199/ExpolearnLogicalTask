package com.expolearn;

import java.util.Scanner;

public class CheckPalindromeStringOrNot {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String : ");

		String str = sc.next();
		if (str == null) {
			System.out.println("String is null.");
		}

		StringBuilder reversed = new StringBuilder();
		char[] characters = str.toCharArray();

		for (int i = characters.length - 1; i >= 0; i--) {
			reversed.append(characters[i]);
		}

		String revString = reversed.toString();

		if (str.equalsIgnoreCase(revString)) {
			System.out.println("Palindrome");
		} else
			System.out.println("Not Palindrome");

	}
}
