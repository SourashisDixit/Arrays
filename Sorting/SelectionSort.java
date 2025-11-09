package com.array.Sorting;

import java.util.Arrays;

public class SelectionSort {
	public static int[] sort(int arr[] ) {
		
		for(int i=0;i<arr.length;i++) {
			int ind=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[ind]) {
					ind=j;
				}
			}
			if(i!=ind) {
				arr[i]=arr[i]+arr[ind];
				arr[ind]=arr[i]-arr[ind];
				arr[i]=arr[i]-arr[ind];
			}
		}
		
		
		return arr;
	}
	
public static void main(String[] args) {
	
	int arr[]= {30,10,40,50,60};
	int res[]=sort(arr);
	System.out.println(Arrays.toString(res));
	
}
}
