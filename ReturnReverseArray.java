package com.array;

import java.util.Arrays;

public class ReturnReverseArray {

	
	public static int[] reverse(int arr[]) {
		int newarr[]=new int[arr.length];
		int j=0;
		for(int i=arr.length-1;i>=0;i--) {
			newarr[j]=arr[i];
			j++;
		}
		
		return newarr;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {10,20,30,40};
		int []rev=reverse(arr);
		
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(rev));
		
	}

}
