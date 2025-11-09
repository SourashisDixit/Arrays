package com.array;

public class ThirdMaximum {
	
	public static int thirdMax(int arr[]) {
		int max1 = Integer.MIN_VALUE;
		int max2 = Integer.MIN_VALUE;
		int max3 = Integer.MIN_VALUE;
		
		for (int i = 0; i <= arr.length - 1; i++) {
			
			if (arr[i] > max1) {
				max3 = max2;
				max2 = max1;
				max1 = arr[i];
			} 
			else if (arr[i] > max2 && arr[i] != max1) {
				max3 = max2;
				max2 = arr[i];
			} 
			else if (arr[i] > max3 && arr[i] != max2 && arr[i] != max1) {
				max3 = arr[i];
			}
		}
		return max3;
	}

	public static void main(String[] args) {
		int arr[] = {11, 2, 3, 4, 5, 11};
		System.out.println("Third maximum number is: " + thirdMax(arr));
	}
}
