package com.kiran.practice;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class CountDuplicateCharacters {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		Map<Character,Integer> countCharsMap=new HashMap<>();
		char[] inputChars=s.toCharArray();
		for(char ch:inputChars) {
			if(countCharsMap.containsKey(ch)) {
				countCharsMap.put(ch,countCharsMap.get(ch)+1);
			}
			else {
				countCharsMap.put(ch, 1);
			}
		}
		
		System.out.println("Duplicate chars in given input string are: ");
		Set<Character> uniqueChars=countCharsMap.keySet();
		for(char ch:uniqueChars) {
			if(countCharsMap.get(ch)>1) {
				System.out.println(ch+":"+countCharsMap.get(ch));
			}
		}
		


	}

}
