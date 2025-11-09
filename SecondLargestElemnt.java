package com.array;

public class SecondLargestElemnt {
	
	public static int secondMax(int arr[]) {
		int max1=Integer.MIN_VALUE;
		int max2=Integer.MIN_VALUE;
		
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i]>max1) {
				max2=max1;
				max1=arr[i];
			}else if(arr[i]>max2 && arr[i]!=max1) {
				max2=arr[i];
			}
		}
		return max2;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]= {11,2,3,4,5,11,11};
System.out.println(secondMax(arr));
		
		
	}

}