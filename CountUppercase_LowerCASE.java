package com.expolearn;

import java.util.Scanner;

public class CountUppercase_LowerCASE {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String : ");

		String sentence = sc.next();

		String[] words = sentence.split(" ");

		int countU = 0;
		int countL = 0;

		for (String word : words) {

			char[] ch = word.toCharArray();
			for (char c : ch) {

				for (int i = 65; i <= 90; i++) {
					// uppercase

					if (c == i) {
						countU++;
					}

				}

				for (int i = 97; i <= 122; i++) {
					// lowwercase

					if (c == i) {
						countL++;
					}

				}
			}
		}
		System.out.println("Uppercase char count : " + countU);
		System.out.println("Lowercase char count : " + countL);

	}
}
