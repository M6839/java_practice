package com.kiran.practice;

public class SumOfDigitsEqualToSingle {
	public static void main(String[] args) {
		int num=97845;
		System.out.println(sumOfnumbers(num));
	}
	public static int sumOfnumbers(int num) {
		int sum=0;
		while(num!=0) {
			int digit=num%10;
			sum+=digit;
			num=num/10;
			
		}
		if(0<sum && sum<10) {
			return sum;
		}
		else {
			return sumOfnumbers(sum);
		}
	}

}
