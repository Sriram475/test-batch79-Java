//Write a Java Program to find the frequency of the characters in a string using HashMap 
//Input :-Hello
//Output:- 
//H -> 1
//e-> 1
//l-> 2
//o -> 1

package com.collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TestFrequencyDemo {
	
	public static void main(String[] args) {
		
	  Scanner sc = new Scanner(System.in);
	  System.out.println("enter a string");
	  String s = sc.next();
	  Map<Character,Integer> map = new HashMap<>();
      for(int i=0;i<s.length();i++) {
    	 char ch = s.charAt(i);
    	 map.put(ch,map.getOrDefault(ch,0)+1);
      }
      System.out.println(map);
	}

}
