package com.array;

import java.util.Arrays;

public class SwappingArray {
	public static void reverse(int arr[]) {
		
		System.out.print("Before Swapping Array-->");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
			
		}
	System.out.println();
	
	int start=0;
	int last=arr.length-1;
		int temp=0;
		
		while(start<last) {
			temp=arr[start];
			arr[start]=arr[last];
			
			arr[last]=temp;
			start++;
			last--;
		}
		
//		System.out.print("After Swapping Array-->");
//		for(int i=0;i<arr.length;i++) {
//			
//			System.out.print(arr[i]+" ");
//		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {10,20,30,40};
		reverse(a);
		
		System.out.println(Arrays.toString(a));
		
		
	}

}
