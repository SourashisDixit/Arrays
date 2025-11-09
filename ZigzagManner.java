package com.array;

import java.util.Arrays;

public class ZigzagManner {

	public static int[] test(int a[],int b[]) {
		int c[]=new int[a.length+b.length];
		int j=0,k=0,i=0;
		while(i<c.length) {
		if(j<a.length) {
			c[i++]=a[j++];
		}
		if(k<b.length) {
			c[i++]=b[k++];
		}
			
		}
		
		
		
		return c;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {10,30,50,70,90,110};
		int b[]={20,40};
		int res[]=test(a,b);
		System.out.println(Arrays.toString(res));
	}

}