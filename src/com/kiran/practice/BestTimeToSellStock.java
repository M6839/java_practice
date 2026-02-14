package com.kiran.practice;

public class BestTimeToSellStock {
	public static void main(String[] args) {
		int[] prices=new int[] {230,450,120,400,300};
		int min=prices[0];
		int maxProfit=prices[0];
		for(int i:prices) {
			min=Math.min(min,i);
			maxProfit=Math.max(maxProfit, i-min);
		}
		System.out.println(maxProfit);
	}
	

}
