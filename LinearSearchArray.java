package com.array;

public class LinearSearchArray {

	public static boolean search(int arr[],int target) {
		boolean res=false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target) {
				res=true;
				
			}
		}
		
		
		return res;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,20,30,40,60};
		int target=20;
		boolean res=search(arr,target);
		System.out.println(res);

	}

}
