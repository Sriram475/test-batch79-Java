package com.collections;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class TestLinkedlistDemo {

	public static void main(String[] args) {

		List<Integer> list = new LinkedList<Integer>();

		list.add(10);
		list.add(20);
		list.add(30);

		list.addFirst(5);
		list.addLast(40);

		System.out.println(list);
		
		ListIterator<Integer> it = list.listIterator();
		
		while(it.hasPrevious()) {
		System.out.println(it.previous());
		}
	}

}
