package com.kiran.practice;

import java.util.Scanner;

public class NoOfDigtsInNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n= sc.nextInt();
		int count=0;
		if(n<0) {
			count=n*-1;
		}
		else if(n==0) {
			count=1;
		}
		else {
			while(n!=0) {
				n=n/10;
				count++;
			}
		}
		System.out.println("number of digits in number:"+count);
	}

}
