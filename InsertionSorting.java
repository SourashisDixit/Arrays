package com.array;

import java.util.Arrays;

public class InsertionSorting {

	
	public static void sorting(int arr[]) {
		for(int i=1;i<arr.length;i++) {
			int j=i-1;
			int key=arr[i];
			while(j>=0&&arr[j]>key) {
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=key;
		}
		
		
	}
	public static void main(String[] args) {
	int arr[]= {10,45,5,7,1};
	sorting(arr);
	System.out.println(Arrays.toString(arr));
	}

}
