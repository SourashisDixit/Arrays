package com.array;

public class PalindromArray {
	
	public static void palindrom(int a[]) {
		
		int start=0;
		int end=a.length-1;
		boolean ispalindrom=true;
		while(start<end) {
			if(a[start]!=a[end]) {
				ispalindrom=false;
				break;
				
			}
			start++;
			end--;
			
		}
		if(ispalindrom) {
			System.out.println("it is a palindrom");
		}else {
			System.out.println("it is not a palindrom");
		}
		
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {10,20,20,10};
		palindrom(a);
		
	}

}
