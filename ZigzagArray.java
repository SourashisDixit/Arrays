package com.array;

import java.util.Arrays;

public class ZigzagArray {
	
	public static int[] zigzag(int a[],int b[]) {
		int i=0,j=0,k=0;
		int c[]=new int[a.length+b.length];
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

		int a[]= {10,30,50};
		int b[]= {20,40,60,70,80,90};
		System.out.println(Arrays.toString(zigzag(a,b)));
}
	}


