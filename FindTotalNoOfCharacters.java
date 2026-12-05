package com.expolearn;

import java.util.Scanner;

public class FindTotalNoOfCharacters {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter String : ");

		String sentence = sc.nextLine();

		String[] words = sentence.split(" ");

		int count = 0;

		for (String word : words) {

			char[] ch = word.toCharArray();
			for (char c : ch) {

				count++;

			}
		}
		System.out.println("Total character" + " count : " + count);

	}
}
