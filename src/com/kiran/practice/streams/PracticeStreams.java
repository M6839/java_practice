package com.kiran.practice.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PracticeStreams {

	public static void main(String[] args) {
		
		// for strings
		/*    Basics
	1. Convert a list of strings to uppercase, sort them and print
	2. Get the list of strings where the length of each element is greater than 5 and get the count
	3. Remove duplicates from a list
	4. Get the list of strings having a particular word 
	5. Write a Java program to remove strings that start with a specific word from a list using streams.
	6. Find the first element in a list that starts with a particular letter
	7. Get the length of each name in a list
		  */
		
		/*  Intermediate

	8. Sort the list of strings based on their lengths in ascending/descending order.
	9. Find the longest word in the list.
	10. Get the list of strings having vowels
	11. convert a list of strings into a single string, separated by commas, using streams
	12. Write a Java program to create a new list of strings, where each string is reversed from the original list, using Java streams.
	13. Write a Java program to remove all strings from the list that are empty or null using streams.   */
		
		/*   Advanced
	14. Given a list of strings, group a list of strings by the first letter of each string using streams
	15. Given a list of strings, group a list of strings by the length of the string 
	16. Given a list of strings, create a map where the key is the first letter of the string, and the value is a list of strings that start with that letter using streams
	17. Given a list of strings, group the list of strings with vowels and no vowels into two lists
	18. Given a list of strings print only the string elements excluding the digits using streams.
	19. Given a list of strings find the first element having the length as 10 if not handle exceptions
	20. Reverse the list of strings using streams api  */
		
		List<String> li=new ArrayList<>();
		li.add("kiran");
		li.add("kumar");
		li.add("phani");
		li.add("ram");
		li.add("varaprasad");
		li.add("kiran");
		li.add("kalyan");
		System.out.println("1. Convert a list of strings to uppercase , sort them and print");
		List<String> result1=li.stream().map(String::toUpperCase).sorted().collect(Collectors.toList());
		System.out.println(result1);
		System.out.println("2. Get the list of strings where the length of each element is greater than 5 and get the count");
	    long  result2=li.stream().filter(s->s.length()>5).count();
		System.out.println(result2);
		System.out.println("3. Remove duplicates from a list");
		List<String> result3=li.stream().distinct().collect(Collectors.toList());
		System.out.println(result3);
		System.out.println("4. Get the list of strings having a particular word ");
		List<String> result4=li.stream().filter(s->s.contains("an")).collect(Collectors.toList());
		System.out.println(result4);
		System.out.println("5.Write a Java program to remove strings that start with a specific word from a list using streams.");
	    List<String> result5=li.stream().filter(s->!s.startsWith("ki")).collect(Collectors.toList());
	    System.out.println(result5);
	    System.out.println("6. Find the first element in a list that starts with a particular letter");
	    String result6=li.stream().filter(s->s.startsWith("k")).findFirst().orElse("no word is found");
	    System.out.println(result6);
	    System.out.println("7. Get the length of each name in a list");
	    Map<String,Integer> result7=li.stream().distinct().collect(Collectors.toMap(s->s, String::length));
	    System.out.println(result7);
	    System.out.println("8. Sort the list of strings based on their lengths in ascending/descending order.");
	    List<String> result8=li.stream().sorted((a,b)->a.length()-b.length()).collect(Collectors.toList());
	    System.out.println(result8);
	    System.out.println("9. Find the longest word in the list.");
	    String result9 = li.stream()
	            .max((a, b) -> a.length() - b.length())
	            .orElse("No data");
	    System.out.println(result9);
	    System.out.println("10. Get the list of strings having vowels");
	    List<String> result10=li.stream().map(String::toLowerCase).filter(s->s.contains("a") || s.contains("e") || s.contains("i") || s.contains("o") || s.contains("u")).collect(Collectors.toList());
	    System.out.println(result10);
	    System.out.println("11. convert a list of strings into a single string, separated by commas, using streams");
	    String result11 = li.stream()
	            .collect(Collectors.joining(","));
	    System.out.println(result11);
	    System.out.println("12. Write a Java program to create a new list of strings, where each string is reversed from the original list, using Java streams.");
	    List<String> result12=li.stream().map(s->new StringBuilder(s).reverse().toString()).collect(Collectors.toList());
	    System.out.println(result12);
//		li.add(null);
	    System.out.println("13.Write a Java program to remove all strings from the list that are empty or null using streams.");
	    List<String> result13 = li.stream()
	            .filter(s -> s != null && !s.isEmpty())
	            .collect(Collectors.toList());
	    System.out.println(result13);
	    System.out.println("14. Given a list of strings, group a list of strings by the first letter of each string using streams");
	  Map<Character,List<String>> result14=li.stream().collect(Collectors.groupingBy(s->s.charAt(0)));
	  System.out.println(result14);
	  System.out.println("15. Given a list of strings, group a list of strings by the length of the string ");
	  Map<Integer,List<String>> result15=li.stream().collect(Collectors.groupingBy(s->s.length()));
	  System.out.println(result15);
	  System.out.println( "16. Given a list of strings, create a map where the key is the first letter of the string, and the value is a list of strings that start with that letter using streams");
	  Map<Character,List<String>> result16=li.stream().collect(Collectors.groupingBy(s->s.charAt(0)));
	  System.out.println(result16);
	  System.out.println("17. Given a list of strings, group the list of strings with vowels and no vowels into two lists");
	  Map<Boolean, List<String>> result17 = li.stream()
		        .collect(Collectors.partitioningBy(
		                s -> s.toLowerCase().matches(".*[aeiou].*")
		        ));

		System.out.println(result17);
		li.add("7896");
		System.out.println("18. Exclude digits from strings");

		List<String> result18 = li.stream()
		        .map(s -> s.replaceAll("\\d", ""))
		        .collect(Collectors.toList());

		System.out.println(result18);
		System.out.println("19. Find first element with length 10");

		String result19 = li.stream()
		        .filter(s -> s.length() == 10)
		        .findFirst()
		        .orElseThrow(() -> new RuntimeException("No element with length 10"));

		System.out.println(result19);
	  System.out.println("20.Reverse the list of strings using streams api ");
	  List<String> result20 = li.stream()
		        .sorted((a, b) -> -1)
		        .collect(Collectors.toList());
	  System.out.println(result20);
	  
	  //for numbers
	  /*  Basics
1. Get the even/odd numbers from an array of numbers and list of numbers
2. Get the even/odd numbers between a range 
3. Sort a list of integers in descending/ascending order  
4. Calculate the sum and average of numbers in an array and list of numbers
5. Find the maximum/minimum number in an array/list of numbers */
	  
	 /*  Intermediate
6. Remove duplicate elements from an array/list of integers
7. Convert a list/array of integers to a list of their squares and print them
8. Find the sum of squares of all the numbers in the array/list.
9. Get the second largest number and second smallest  number in a list/array
10. Get the first number greater than 50 in a list/array 
 */
	  
	/* Advanced
11. Get the sum of numbers of a two dimensional array and list of list of integers
12. Convert an array of integers into a map where the key is the number and the value is its square
13. Partition an array of integers into two groups: even and odd using Streams.
14. Calculate the product of all numbers in the array using reduce
15.implement a parallel stream that computes the sum of squares of numbers in an array.*/
	  List<Integer> li2=new ArrayList<>();
	  li2.add(1);  li2.add(2);li2.add(2); li2.add(100); li2.add(23); li2.add(12); li2.add(35); li2.add(78); li2.add(207);
	  System.out.println("1. Get the even/odd numbers from an array of numbers and list of numbers");
	  List<Integer> res1=li2.stream().filter(n->n%2==0).collect(Collectors.toList());
	  System.out.println(res1);
       System.out.println("2. Get the odd numbers between a 10 to 20 ");
       List<Integer> res2=li2.stream().filter(n->n%2!=0 && n>10 && n<20).collect(Collectors.toList());
       System.out.println(res2);
       System.out.println(" 3.Sort a list of integers in descending/ascending order ");
       List<Integer> res3=li2.stream().sorted((a,b)->a-b).collect(Collectors.toList());
       System.out.println(res3);
       System.out.println("4.1 Calculate the sum of numbers in an array and list of numbers");
       int res4_1=li2.stream().reduce(0,Integer::sum);
       System.out.println(res4_1);
       System.out.println("4.2 Calculate the  average of numbers in an array and list of numbers");
       double res4_2=li2.stream().collect(Collectors.averagingDouble(n->n));
       System.out.println(res4_2);
       System.out.println("5.1 Find the minimum number in an array/list of numbers");
       int res5_1=li2.stream().min((a,b)->a-b).orElseThrow();
       System.out.println(res5_1);
       System.out.println("5.2 Find the maximum number in an array/list of numbers");
       int res5_2=li2.stream().max((a,b)->a-b).orElseThrow();
       System.out.println(res5_2);
       System.out.println("6. Remove duplicate elements from an array/list of integers");
       List<Integer> res6=li2.stream().distinct().toList();
       System.out.println(res6);
       System.out.println("7. Convert a list/array of integers to a list of their squares and print them");
       List<Integer> res7=li2.stream().map(n->n*n).toList();
       System.out.println(res7);
       System.out.println("8.Find the sum of squares of all the numbers in the array/list.");
       int res8=res7.stream().reduce((a,b)->a+b).orElseThrow();
       System.out.println(res8);
       System.out.println("9. Get the second largest number and second smallest  number in a list/array");
       int res9_1=li2.stream().sorted((a,b)->a-b).skip(1).findFirst().orElseThrow();
       int res9_2=li2.stream().sorted((a,b)->b-a).skip(1).findFirst().orElseThrow();
       System.out.println(res9_1);
       System.out.println(res9_2);
       System.out.println("10. Get the first number greater than 50 in a list/array ");
       int res10=li2.stream().filter(n->n>50).findFirst().orElseThrow();
       System.out.println(res10);
       System.out.println("11. Get the sum of numbers of a two dimensional array and list of list of integers");
       List<List<Integer>> li3=List.of(List.of(2,3,4,5,6),List.of(7,8,9,2,3));
       int res11 = li3.stream()
    	        .flatMap(List::stream)
    	        .reduce(0, Integer::sum);
    	System.out.println(res11);
       System.out.println("12. Convert an array of integers into a map where the key is the number and the value is its square");
       Map<Integer,Integer> res12=li2.stream().distinct().collect(Collectors.toMap(n->n, n->n*n));
       System.out.println(res12);
       System.out.println("13. Partition even and odd");
       Map<Boolean, List<Integer>> res13 = li2.stream()
               .collect(Collectors.partitioningBy(n -> n % 2 == 0));
       System.out.println(res13);

       System.out.println("14. Calculate the product of all numbers in the array using reduce");
       int res14=li2.stream().reduce((a,b)->a*b).orElseThrow();
       System.out.println(res14);
       System.out.println("15.implement a parallel stream that computes the sum of squares of numbers in an array.");
		int res15 = li2.parallelStream()
		        .map(n -> n * n)
		        .reduce(0, Integer::sum);
		
		System.out.println(res15);
	}

}
