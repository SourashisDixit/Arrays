package com.array;

import java.util.Arrays;

public class Rightrotation {

//	public static int[] rotation(int arr[]) {
//		int[] c=new int[arr.length];
//	int temp=arr[arr.length-1];
//		for(int i=arr.length-1;i>=0;i--) {
//			c[i+1]=arr[i];
//		}
//		
//		
//		c[0]=temp;
//		
//		return c;
//	}
//	public static void rotation(int arr[]) {
//	
//	int temp=arr[arr.length-1];
//		for(int i=arr.length-2;i>=0;i--) {
//			arr[i+1]=arr[i];
//		}
//		
//		
//		arr[0]=temp;
//		
//		
//	}
	
	
	public static int[] rotation(int arr[]) {
		int c[]=new int[arr.length];
		int temp=arr[arr.length-1];
		for(int i=arr.length-2;i>=0;i--) {
			c[i+1]=arr[i];
		}
		c[0]=temp;
		
		return c;
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,20,30,40};
		//System.out.println(Arrays.toString(rotation(arr)));
		int res[]=rotation(arr);
		System.out.println(Arrays.toString(res));

	}

}
