package com.array;

public class ReverseArray {
	public static int reverse(int arr[]) {
		
		
		System.out.print("Reverse Array-->");
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]+" ");
			
		}
		return 0;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {10,20,30,40};
		reverse(arr);
		
	}

}