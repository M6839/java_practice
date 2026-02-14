package com.kiran.practice;

import java.util.Arrays;

public class RemoveDuplicatesFromSortedArray {
	public static void main(String[] args) {
		int[] nums= {1,2,3,3,4,5,5,7,7};
		System.out.println(Arrays.toString(nums));
		int j=1;
		for(int i=1;i<nums.length;i++) {
			if(nums[i]!=nums[i-1]) {
				nums[j++]=nums[i];
			}
			
		}
		System.out.println(j);
		
	}

}
