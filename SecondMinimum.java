package com.array;

public class SecondMinimum {

	public static int findMax(int arr[]) {
		int min1=Integer.MAX_VALUE;
		int min2=Integer.MAX_VALUE;
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i]<min1) {
				min2=min1;
				min1=arr[i];
			}else if(arr[i]<min2 &&arr[i]!=min1 ) {
				min2=arr[i];
			}
		}
		return min2;
			
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {12,34,56,87,87,34};
		
System.out.println(findMax(arr));

		
	}

}
