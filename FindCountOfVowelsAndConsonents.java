package com.expolearn;

import java.util.Scanner;

public class FindCountOfVowelsAndConsonents {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String : ");

		String sent = sc.nextLine();

		String[] words = sent.split(" ");

		int countV = 0;
		int countC = 0;

		for (String word : words) {

			char[] chr = word.toCharArray();

			for (char ch : chr) {

				if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {

					if (ch == 'A' || ch == 'a' || ch == 'E' || ch == 'e' || ch == 'I' || ch == 'i' || ch == 'O'
							|| ch == 'o' || ch == 'U' || ch == 'u') {
						countV++;
					} else {
						countC++;
					}
				}

			}

		}
		System.out.println("vowels count : " + countV);
		System.out.println("Consonent count : " + countC);
	}

}
