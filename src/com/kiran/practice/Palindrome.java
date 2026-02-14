package com.kiran.practice;

import java.util.Scanner;

public class Palindrome {
	public static int isPalindrome(int num) {
		int rev=0;
		int r;
		while(num!=0) {
			r=num%10;
			rev=rev*10+r;
			num=num/10;
		}
		
		return rev;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n= sc.nextInt();
		int reverse=isPalindrome(n);
		System.out.println("Given number is palindrome:"+ (n==reverse));
		
		
	}
}
