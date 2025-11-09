package com.array;

import java.util.Arrays;

public class CopyArrayElement {
	
	
	public static int[] copy(int arr[]) {
		int newarr[]=new int[arr.length];
		for(int i=0;i<newarr.length;i++) {
			if(i<arr.length) {
				newarr[i]=arr[i];
			}
		}
		
		
		return newarr;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int arr[]= {10,20,30,40,50};
		System.out.println(Arrays.toString(copy(arr)));
		
	}

}
