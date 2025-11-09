package com.array;

import java.util.Arrays;

public class Bubblesort {
	public static void sortOrder(int arr[]) {
		for(int i=0;i<arr.length-1;i++) {
			for(int j=0;j<arr.length-1-i;j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {30,9,18,20,1,90,4,3};
sortOrder(arr);
System.out.println(Arrays.toString(arr));
	}

}
