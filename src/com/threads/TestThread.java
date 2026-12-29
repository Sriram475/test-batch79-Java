package com.threads;

public class TestThread extends Thread {
	
	public void run() {
	 System.out.println("In run method");
	}

	public static void main(String[] args) {
      TestThread t = new TestThread();
      t.start();
	}
}
