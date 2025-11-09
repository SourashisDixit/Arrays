package com.array;

import java.util.Scanner;

public class UsingScanner {
	public static void scanner(int a[]) {
		for(int i=0;i<=a.length-1;i++) {
			System.out.println(a[i]+" ");
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number of Element.");
		
		int num=sc.nextInt();
		int a[]=new int[num];
		
		System.out.print("Enter " + num + " elements:");

		for(int i=0;i<num;i++) {
			a[i]=sc.nextInt();
		}
		scanner(a);
		
		
		
	}

}
