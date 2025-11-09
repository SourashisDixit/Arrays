package com.array;

import java.util.Arrays;

public class Leftroatation {
	
	public static int[] rotation(int arr[]) {
		int c[]=new int[arr.length];
		
		int end=arr.length-1;
		int st=0;
		
		int temp=arr[st];
		
		for(int i=1;i<arr.length;i++) {
			c[i-1]=arr[i];
			
		}
		
		c[end]=temp;
		
		
		return c;
	}

	public static void main(String[] args) {
	int arr[]= {10,20,30,40};
System.out.println(Arrays.toString(rotation(arr)));
		
	

	}

}
