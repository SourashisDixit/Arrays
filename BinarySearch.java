package com.array;

import java.util.Arrays;

public class BinarySearch {
public static boolean isSearch(int arr[],int target) {
	
	Arrays.sort(arr);
int st=0;
int end=arr.length-1;

while(st<=end) {
	int mid=(st+end)/2;
	if(target==arr[mid]) {
		return true;
	}
	else if(target>arr[mid]) {
		st=mid+1;
	}else {
		end=mid-1;
	}
}
return false;
	
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {10,7,30,20};
		int target=66;

	if(isSearch(arr,target)) {
		System.out.println("element is found");
	}else {
		System.out.println("Element is not found");
	}
		
	}

}
