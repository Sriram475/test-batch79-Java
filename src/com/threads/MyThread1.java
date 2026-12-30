package com.threads;

public class MyThread1 extends Thread {

	public static void main(String[] args) {

	  MyThread1 m = new MyThread1();
	  MyThread1 m1 = new MyThread1();
	  m.start();
	  m1.start();
	}
    
	@Override
	public void run() {
		
	}

}
