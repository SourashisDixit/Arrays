package com.array;

public class MaximumNum {

	public static int findMax(int arr[]) {
		int max=Integer.MIN_VALUE;
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		return max;
			
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {12,34,56,87};
		
System.out.println(findMax(arr));

		
	}

}
