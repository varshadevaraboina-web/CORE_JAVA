package com.threads;

public class Threads2 implements Runnable {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread());
		System.out.println("Main method started");
		Threads2 t = new Threads2();
		Thread t1 = new Thread(t);
		t1.start();

	}

	@Override
	public void run() {
		System.out.println(Thread.currentThread());
		System.out.println("Run Method implementing from Runnable Interface");

	}

}
