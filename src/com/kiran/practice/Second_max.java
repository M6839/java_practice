package com.kiran.practice;

public class Second_max {
	public static void main(String[] args) {
		int arr[]={45,67,34,98,102,689,43};
		int first_max=arr[0];
		int second_max=arr[0];
		for(int i=0;i<arr.length;i++) {
			int num=arr[i];
			if(num>first_max) {
				second_max=first_max;
				first_max=num;
			}
		}
		System.out.println("The second max:"+second_max);
	}

}
