package com.array;

public class MinimumValue {

	public static int findMax(int arr[]) {
		int min=Integer.MAX_VALUE;
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		return min;
			
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {12,34,56,87};
		
System.out.println(findMax(arr));

		
	}

}
