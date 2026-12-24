package com.collections;

import java.util.ArrayList;

public class TestArraylistDemo1 {

	public static void main(String[] args) {
     
	ArrayList<Integer> list = new ArrayList<Integer>();
	
	 list.add(2);
	 list.add(3);
	 list.add(13);
	 list.add(11);
	 list.add(22);
	 list.add(14);
	 list.add(15);
	 list.add(35);
	 list.add(40);
	 
	 System.out.println(list);
	 
	 list.add(null);
	 list.add(null);
	 list.add(null);
/// Adding element at the end of the list
	 list.add(2);
/// Adding element by giving the index
/// if we give the index more than the size of list then we wil get a IndexOutOfBoundsException
	 list.add(13, null);
	 System.out.println(list.get(3));
/// Returns the index of the first occurrence of the specified element in this list,
/// or -1 if this list does not contain the element.
	 System.out.println(list.indexOf(null));
	 System.out.println(list);
	}

}
