package com.kiran.practice;

import java.util.Scanner;

public class ReverseOfString {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String reverseString="";
//		for(int i=s.length()-1;i>=0;i--) {
//			reverseString=reverseString+s.charAt(i);
//		}
//		System.out.println(reverseString);
		for(int i=0;i<s.length();i++) {
			reverseString=s.charAt(i)+reverseString;
		}
		System.out.println(reverseString);
	}

}
