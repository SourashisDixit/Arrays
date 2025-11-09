package com.array;

import java.util.Scanner;

public class ScannerClasString {
	
	public static void test(String arr[]) {
		
		for(int i=0;i<=arr.length-1;i++) {
			System.out.println(arr[i]);
		}
	}
	
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size --->");
		int s=sc.nextInt();
		  sc.nextLine();
		String []arr=new String[s];
		 System.out.println("Enter " + s + " strings:");
		for(int i=0;i<s;i++) {
			arr[i]=sc.nextLine();
		}
		test(arr);
			
		
	}

}
