package com.array;

public class KSumArray {
	public static void ksum(int arr[],int target) {
		int count=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=i;j<arr.length;j++) {
			if(arr[i]+arr[j]==target) {
				count++;
				System.out.println(i+" "+j);
					
				}
				System.out.println();
			}
			
		}
		System.out.println(count);
		
	}
	public static void main(String[] args) {
		
		int arr[]= {1,2,3};
		int target=3;
		ksum(arr,target);
	}

}
