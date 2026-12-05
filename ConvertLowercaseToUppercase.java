package com.expolearn;

import java.util.Scanner;

public class ConvertLowercaseToUppercase {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Statement : ");
		String str1 = sc.nextLine();
		String str = str1.toLowerCase();
		if (str == null) {
			System.out.println("String is empty.");
		}
		String[] words = str.split(" ");

		int ascii;
		char ch = 0;
		char chU = 0;

		for (String word : words) {

			for (int i = 0; i < word.length(); i++) {

				ch = word.charAt(i);

				ascii = ch; // converting char to ascii code

				chU = (char) (ascii - 32); // converting lowercase ascii to uppercase ascii to lowercase characters.
				System.out.print(chU);

			}
			System.out.print(" ");
		}

	}
}
