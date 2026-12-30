package com.threads;

public class Thread1 extends Thread {

	public static void main(String[] args) {

		Thread1 t = new Thread1();
		System.out.println("main method started");
		System.out.println("Thread1");
		t.start();
		Thread2 t1 = new Thread2();
		t1.start();

	}

	public void run() {

		System.out.println("run method1");
	}

}

class Thread2 extends Thread {

	public void run() {

		System.out.println("Thread2");
		System.out.println("run method2");
	}

}
