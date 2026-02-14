package com.kiran.practice;

import java.util.Scanner;

public class ReverseEachWordOfString {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] words=s.split(" ");
		String reverseString="";
		for(int i=0;i<words.length;i++) {
			String word=words[i];
			String wordReverse=" ";
			for(int j=0;j<word.length();j++) {
				wordReverse=word.charAt(j)+wordReverse;
			}
			reverseString=reverseString+wordReverse;
			
		}
		System.out.println(reverseString);
	}

}
