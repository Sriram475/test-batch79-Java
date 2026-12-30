package com.threads;

public class TestThread1 implements Runnable {

	public static void main(String[] args) {
		
	   TestThread1 t1 = new TestThread1();
		Thread t = new Thread(t1);
        t.start();
        
		for (int i = 0; i < 5; i++) {
			System.out.println(Thread.currentThread() + " " + i);
		}
	}

	@Override
	public void run() {

		for (int i = 0; i < 5; i++) {
			System.out.println(Thread.currentThread() + " " + i);
		}
	}
}
