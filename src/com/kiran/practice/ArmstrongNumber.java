package com.kiran.practice;

import java.util.Scanner;

public class ArmstrongNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n= sc.nextInt();
		int digit;
		int arm=0;
		while(n!=0) {
			digit=n%10;
			arm=arm+digit*digit*digit;
			n=n/10;
			
		}
		if(arm==n) {
			System.out.println("given number is armstrong number");
		}
		else {
			System.out.println("given number is not armstorng number");
		}
	}

}
