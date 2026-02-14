package com.kiran.practice.seacrchingandsorting;

public class LinearSearch {
	static int linearSearch(int targ,int arr[] ){
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==targ) {
				return i;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		int[] array= {2,67,87,99,34,6,31};
		int target=109;
		int res=linearSearch(target,array);
		System.out.println(res==-1?"Given element not found":"Given element found at index "+res);
	}

}
