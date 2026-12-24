package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo1 {

	public static void main(String[] args) {
	  
	 Collection<Integer> c = new ArrayList<>();
	 c.add(2);
	 c.add(3);
	 c.add(13);
	 c.add(11);
	 c.add(22);
	 c.add(14);
	 c.add(15);
	 c.add(35);
	 c.add(40);
	 
	 System.out.println(c);
	 
	 int evencount=0;
	 int oddcount=0;
	 
	 for(int n : c) {
	   if(n%2==0) {
		 evencount++;
	   }else {
		 oddcount++;
	   }
	 }
	 
	 System.out.println("Even numbers count is:" + evencount);
	 System.out.println("Odd numbers count is:" + oddcount);

	}

}
