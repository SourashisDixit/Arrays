package com.array;

import java.util.Arrays;

public class ZeroAndOneIndex {

	 
		public static int[] arrange(int arr[]) {
			int c[]=new int[arr.length];
			int j=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<0) {
	    	c[j++]=arr[i];		
			}
		}
			
		

		for(int i=0;i<arr.length;i++) {
			if(arr[i]>=0) {
	    	c[j++]=arr[i];		
			}
		}
		return c;
			
			
		}
		

		public static void main(String[] args) {
			// TODO Auto-generated method stub

			int arr[]= {-2,30,10,-4,-5,10};
			int res[]=arrange(arr);
			System.out.println(Arrays.toString(res));
			
			
		}

	

}
