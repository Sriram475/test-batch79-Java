package com.collections;

import java.util.ArrayList;

public class TestArraylistDemo {

	public static void main(String[] args) {
		
	 ArrayList<Integer> l = new ArrayList<>();
	 l.add(2);
	 l.add(3);
	 l.add(13);
	 l.add(11);
	 l.add(22);
	 l.add(14);
	 l.add(15);
	 l.add(35);
	 l.add(40);
	 
	 System.out.println(l);
	 int max = Integer.MIN_VALUE;
	 int secondmax = Integer.MIN_VALUE;
	 for(int i : l) {
	   if(i>max) {
		 secondmax = max;
		 max = i;
	   }
	   else if(i>secondmax && secondmax != max) {
		  secondmax = i;
	  }
	 }
	 System.out.println("Max element is:" + max);
	 System.out.println("Second max element is:" + secondmax);
	}
}
