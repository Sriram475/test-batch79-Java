package com.threads;

public class MyThread01 extends Thread {

	public static void main(String[] args) {

	  MyThread01 m = new MyThread01();
	  MyThread01 m1 = new MyThread01();
	  m.start();
	  m1.start();
	}
    
	@Override
	public void run() {
		
	}

}
