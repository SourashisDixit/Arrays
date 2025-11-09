package com.array;

import java.util.Arrays;

public class ReturnSwappingArray {
	public static int [] swap(int arr[]) {
		int newarr[]=new int[arr.length];
	
		int start=0;
		int end=arr.length-1;
		int j=0;
		
		int	temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			
		
		for(int i=0;i<=arr.length-1;i++) {
			newarr[j++]=arr[i];
			
		}
		return newarr;
		
	}
	public static void main(String[] args) {
		
		int a[]= {10,20,30,40,50,60};
//		int res[]=swap(a);
		
		int [] res=swap(a);

		System.out.println(Arrays.toString(res));
		
	}

}
