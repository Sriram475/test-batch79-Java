package com.threads;

public class MyThread extends Thread {

	public static void main(String[] args) {

		
		MyThread m = new MyThread();
		m.start();
		
		
		for (int i = 0; i < 10; i++) {
			System.out.println("In main method");
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println("In run ");
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
