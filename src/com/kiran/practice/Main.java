package com.kiran.practice;

class Printer {
    private int num = 1;
    private final int max = 10;

    public synchronized void printOdd() {
        while (num < max) {
            while (num % 2 == 0) {
                try { wait(); } catch (Exception e) {}
            }
            System.out.println("Odd  : " + num);
            num++;
            notify();
        }
    }

    public synchronized void printEven() {
        while (num < max) {
            while (num % 2 == 1) {
                try { wait(); } catch (Exception e) {}
            }
            System.out.println("Even : " + num);
            num++;
            notify();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Printer p = new Printer();

        new Thread(p::printOdd).start();
        new Thread(p::printEven).start();
    }
}
