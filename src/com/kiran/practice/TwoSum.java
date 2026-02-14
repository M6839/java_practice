package com.kiran.practice;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
	public  int[] twoSum(int[] arr,int k) {
		Map<Integer,Integer> map=new HashMap<>();
		for(int i=0;i<arr.length;i++) {
			int diff=k-arr[i];
			if(map.containsKey(diff)) {
				return new int[]{map.get(diff),i};
			}
			map.put(arr[i],i);
		}
		return new int[]{};
	}
	
	
	public static void main(String[] args) {
		int[] arr=new int[] {2,3,4,5,6,7};
		int k=12;
		TwoSum obj=new TwoSum();
		obj.twoSum(arr,k) ;
		
		
	}

}
