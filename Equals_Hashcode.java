package com.core;

import java.util.Collections;
import java.util.HashSet;

public class Equals_Hashcode {

	public static void main(String[] args) {
		
//		Compare objects using both equals() and hashCode(), including use in a HashSet
		
		Student std = new Student(1, "Aarti", "Ravet", 963258741l);
		Student std1 = new Student(2, "Puja", "Pune", 863258741l);
		Student std2 = new Student(3, "Jaya", "Sangli", 763258741l);
		Student std3 = new Student(1, "Aarti", "Ravet", 963258741l);
		Student std4 = new Student(2, "Puja", "Pune", 863258741l);
		
		
		HashSet<Student> set = new HashSet<Student>();
		
		Collections.addAll(set, std, std1, std2, std3, std4);
		
		for(Student s : set) {
		System.out.println("Student details : " + s);
		}
	}
}
