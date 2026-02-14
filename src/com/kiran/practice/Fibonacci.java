package com.kiran.practice;

import java.util.Scanner;

public class Fibonacci {
	public static void main(String[] args) {
		int first=0;
		int second=1;
		Scanner sc=new Scanner(System.in);
		int n= sc.nextInt();
		for(int i=0;i<n;i++) {
			System.out.print(first+ " ");
			int next=first+second;
			first=second;
			second=next;
			
		}
	}

}
