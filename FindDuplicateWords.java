package com.expolearn;

import java.util.Arrays;
import java.util.Scanner;

public class FindDuplicateWords {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Sentence : ");

		String sent = sc.nextLine();

		String[] words = sent.split(" ");

		int count = 0;

		if (sent.isEmpty()) {
			System.out.println("Sentence Cannot be empty.");

		} else if (sent.length() == 1) {
			System.out.println("Enter Full Sentence.");
		} else {

//finding count of duplicates			

			for (int j = 0; j < words.length; j++) {

				for (int i = j + 1; i < words.length; i++) {

					if (words[j].length() == words[i].length()) {

						if (words[j].equalsIgnoreCase(words[i])) {
//							duplicateWords[i] = word;
							count++;

						}

					}

				}

			}
			System.out.println("Count : " + count);

			// initializing size
			String[] duplicateWords = new String[count];

			for (int j = 0; j < words.length; j++) {

				for (int i = j + 1; i < words.length; i++) {

					if (words[j].length() == words[i].length()) {

						if (words[j].equalsIgnoreCase(words[i])) {
							duplicateWords[j] = words[j];

						}

					}

				}

			}
			System.out.println("duplicateWords : " + Arrays.deepToString(duplicateWords));
		}
	}
}
