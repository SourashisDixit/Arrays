package com.array;

import java.util.LinkedHashSet;

public class RemoveDuplicateusingCollection {
	public static LinkedHashSet<Integer> removeduplicates(int arr[]){
		LinkedHashSet<Integer>set=new LinkedHashSet<>();
		for(int i=0;i<arr.length;i++) {
			set.add(arr[i]);
		}
		
		
		return set;
		
	}
	public static void main(String[] args) {
		int a[]= {10,20,30,10,20,40,50};
		System.out.println(removeduplicates(a));
		
	}

}
