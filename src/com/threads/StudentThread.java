package com.threads;

class Student extends Thread {
	int id;
	String name;

	public Student(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public void run() {
		System.out.println("name: " + name + " id : " + id);
	}
}

public class StudentThread {
	public static void main(String[] args) {
      Student s1 = new Student(1,"a");
      Student s2 = new Student(2,"b");
      Student s3 = new Student(3,"c");
      Student s4 = new Student(4,"d");
      Student s5 = new Student(5,"e");
      
      s1.start();
      s2.start();
      s3.start();
      s4.start();
      s5.start();
      s3.setPriority(Thread.MAX_PRIORITY);
      
      
	}
}
