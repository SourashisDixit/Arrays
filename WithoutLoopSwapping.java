package com.array;

import java.util.Arrays;

public class WithoutLoopSwapping {
	public static void swap(int arr[]) {
		int end=arr.length-1;
		int temp=arr[0];
		arr[0]=arr[end];
		arr[end]=temp;
		
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}
	public static void main(String[] args) {
		int arr[]= {10,20,30,40,50};
		
		swap(arr);
		//System.out.println(Arrays.toString(arr));
		
	}

}