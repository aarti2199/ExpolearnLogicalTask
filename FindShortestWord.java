package com.expolearn;

import java.util.Scanner;

public class FindShortestWord {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Sentence : ");

		String sent = sc.nextLine();

		String shortestWord = null;

		int count = Integer.MAX_VALUE;
		int length;

		if (sent.length() == 0) {
			System.out.println("Input Cannot be null.");
		}
		if (sent.length() == 1) {
			System.out.println("Enter Full Sentence.");
		}

		String[] words = sent.split(" ");
		for (String word : words) {
			length = word.length();
			if (length < count) {
				shortestWord = word;
				count = length;
				
			}
		}
        System.out.println("shortestWord : " + shortestWord);
	}
}
