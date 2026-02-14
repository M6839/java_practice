package com.kiran.practice.multithreading;

public class SynchronizedClass {
	
	private int count = 0;

    // synchronized method
    public synchronized void increment() {
        count++;
    }

    // synchronized block
    public void incrementBlock() {
        synchronized (this) {
            count++;
        }
    }

    public void getCount() { 
    System.out.println("count:"+count);
    	}
    
    public static void main(String[] args) {
		SynchronizedClass sy=new SynchronizedClass();
		sy.increment();
		sy.incrementBlock();
		sy.getCount();
	}

}
