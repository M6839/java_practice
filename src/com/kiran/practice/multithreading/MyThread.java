package com.kiran.practice.multithreading;

public class MyThread extends Thread{
	public void run() {
		System.out.println("Threading with extends keyword: name-"+Thread.currentThread().getName());
	}
	
	public static void main(String[] args) {
		MyThread t1=new MyThread();
		MyThread t2=new MyThread();
		t1.start();
		t2.start();
	}

}
