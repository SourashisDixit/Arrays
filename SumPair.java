package com.array;

import java.util.Arrays;

public class SumPair {

	
	
	public static int[] sumPair(int arr[],int target) {
		int newarr[]=new int[2];
		
		int ind=0;
		for(int i=0;i<=arr.length-1;i++) {
			for(int j=i+1;j<=arr.length-1;j++) {
				if(arr[i]+arr[j]==target) {
					newarr[ind++]=i;
					newarr[ind]=j;
					return newarr;
				}
					
				
			}
		}
		
		
		return newarr;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= {1,8,15,19};
		int target=9;
		int res[]=sumPair(arr, 9);
		System.out.println(Arrays.toString(res));

	}
}
