package com.kiran.practice;

import java.util.Arrays;

public class MoveZerosToEnd {
	public static void main(String[] args) {
		int[] nums=new int[] {2,0,4,5,0,7};
		System.out.println(Arrays.toString(nums));
		int index=0;
		for(int n:nums) {
			if(n!=0) {
				nums[index]=n;
				index++;
			}
		}
		while(index<nums.length) {
			nums[index++]=0;
		}
		System.out.println(Arrays.toString(nums));
	}

}
