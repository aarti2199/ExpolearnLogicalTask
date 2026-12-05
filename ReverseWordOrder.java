package com.expolearn;

import java.util.Scanner;

public class ReverseWordOrder {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Statement : ");
		String str = sc.nextLine();

		if (str == null)
			System.out.println("String is empty.");
		else {
			String[] words = str.split(" ");

			for (int i = 0; i < words.length; i++) {

				char[] characters = words[i].toCharArray();

				for (int j = characters.length - 1; j >= 0; j--) {

					System.out.print(characters[j]);

				}

				System.out.print(" ");
			}

		}
	}
}
