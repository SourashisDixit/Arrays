package com.array;

import java.util.Arrays;

public class CopyArray {
	public static int [] makecopy(int arr[]) {

		
		
		System.out.print("Original Array element --->");
		for(int i=0;i<=arr.length-1;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		int newarr[]=new int[arr.length];
		System.out.print("After Copying Arrays-->");
		for(int i=0;i<=arr.length-1;i++) {
			newarr[i]=arr[i];
		}
		
		
		
		return newarr;
	
	}
	
//	public static void reverse(int arr[]) {
//
//		System.out.print("Reverse the array element-->");
//		
//		for(int i=arr.length-1;i>=0;i--) {
//			System.out.print(arr[i]+" ");
//		}
//		
//		
//	}
	
	
	
public static void main(String[] args) {
	int arr[]= {10,20,30,40};
	int res[]=makecopy(arr);
	System.out.println(Arrays.toString(res));
	
	//reverse(arr);
}
}
