package com.expolearn;

import java.util.Scanner;

public class FindAsciiValues {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Statement : ");
		String str = sc.nextLine();

		if (str == null) {
			System.out.println("String is empty.");
		}

		String[] words = str.split(" ");

		int ascii;

		for (String word : words) {
			for (int i = 0; i < word.length(); i++) {
				char ch = word.charAt(i);

				ascii = ch;
System.out.println("ASCII for " + ch + " is " + ascii);
			}

		}

	}
}
