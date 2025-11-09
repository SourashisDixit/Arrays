package com.array;

import java.util.Arrays;

public class InsertElement {
public static int[] test(int a[]) {
	int index=2;
	int element=30;
	int newarr[]=new int[a.length+1];
	int j=0;
	for(int i=0;i<a.length;i++) {
		if(index==i) {
			newarr[j]=element;
			j++;
		}
		newarr[j]=a[i];
		j++;
	}
	return newarr;
	
}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {12,34,20};
		int res[]=test(a);
		
		System.out.println(Arrays.toString(res));
		
		
	
		
	}

}
