package com.array;

public class MonotonicArray {

	public static void monotonic(int arr[]) {
		boolean inc=true,dec=true;
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]>arr[i+1]) {
				inc=false;
			}
			if(arr[i]<arr[i+1]) {
				dec=false;
				
			}
			
		}
		if(inc||dec) {
			System.out.println("it is a monotonic ");
		}else {
			System.out.println("it is a not monotonic");
		}
		
		
		
	}
	
	public static void main(String[] args) {
		
int arr[]= {1,2,3,3,5};
monotonic(arr);


	}

}
