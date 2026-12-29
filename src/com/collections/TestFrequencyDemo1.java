///Write a Java program to count the frequency of each word
///in a sentence using HashMap.

package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TestFrequencyDemo1 {

	public static void main(String[] args) {
	
	 Scanner sc = new Scanner(System.in);
	 System.out.println("enter a string");
	 String s = sc.nextLine();
	 String[] s1 = s.split(" ");
	 
	 Map<String,Integer> map = new HashMap<>();
	 for(int i=0;i<s1.length;i++) {
		map.put(s1[i],map.getOrDefault(s1[i],0)+1);
	 }
	 
	 System.out.println(map);
 
	}

}
