package com.array;

import java.util.Arrays;

public class RemoteDuplicateOnlyForArray {
	
	public static void remove(int arr[]) {
		for(int i=0;i<=arr.length-1;i++) {
			for(int j=i+1;j<=arr.length-1;j++) {
				if(arr[i]==arr[j]) {
					arr[j]=Integer.MAX_VALUE;
					
				}
			}
			
		}
		
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=Integer.MAX_VALUE) {
				System.out.println(arr[i]);
			}
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int arr[]= {10,20,30,20,10,40};
		remove(arr);
		System.out.println(Arrays.toString(arr));
		
	}

}
