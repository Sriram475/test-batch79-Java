package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo {
	
	public static void main(String[] args) {
		
	 Collection c = new ArrayList();
	 Collection<String> students = new ArrayList<>();
	 c.add(10);
	 c.add("sriram");
	 c.add(true);
	 System.out.println(c);
	 
	 /// System.out.println(c.containsAll(students));
	 students.add("ram");
	 students.add("shiva");
	 students.add("pavan");
	 students.add("charan");
	 c.addAll(students);
	 
	 System.out.println(c);
	 students.clear();
	 System.out.println(c.contains("sri"));
	}

}
