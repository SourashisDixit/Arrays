package com.array;

public class ThirdMinimum {
	
	public static int thirdMin(int arr[]) {
		int min1 = Integer.MAX_VALUE;
		int min2 = Integer.MAX_VALUE;
		int min3 = Integer.MAX_VALUE;
		
		for (int i = 0; i <= arr.length - 1; i++) {
			
			if (arr[i] < min1) {
				min3 = min2;
				min2 = min1;
				min1 = arr[i];
			} 
			else if (arr[i] < min2 && arr[i] != min1) {
				min3 = min2;
				min2 = arr[i];
			} 
			else if (arr[i] < min3 && arr[i] != min2 && arr[i] != min1) {
				min3 = arr[i];
			}
		}
		return min3;
	}

	public static void main(String[] args) {
		int arr[] = {11, 2, 3, 4, 5, 11};
		System.out.println("Third minimum number is: " + thirdMin(arr));
	}
}
