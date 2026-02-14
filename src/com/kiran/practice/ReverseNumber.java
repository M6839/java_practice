package com.kiran.practice;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n= sc.nextInt();
		int reverse=0;
		int r;
		while(n!=0) {
			r=n%10;
			reverse=reverse*10+r;
			n=n/10;
			
		}
		System.out.println("reversed number: "+reverse);
	}

}
