package com.array;

public class SubArray {

	public static void Printsubarray(int arr[]) {
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i;j<arr.length;j++) {
				for(int k=i;k<=j;k++) {
					System.out.print(arr[k]);
				}
				System.out.println();
			}
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {1,2,3,4};
		Printsubarray(a);
		
	}

}
