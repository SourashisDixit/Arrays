package com.array;

public class PalindromWithCharacterArray {
	public static void palindrom(char ch[]) {
		
		int start=0;
		int end=ch.length-1;
		boolean ispalindrom=true;
		while(start<end) {
			
			if(ch[start]!=ch[end]) {
				ispalindrom=false;
				break;
			}
			start++;
			end--;
		
		}
		
		
	if(ispalindrom) {
		System.out.println("it is a palindrom");
		
	}else{
	System.out.println("it is not a paindrome");	
	}
	}
	public static void main(String[] args) {
		char ch[]= {'a','b','b','a'};
		
		palindrom(ch);
	}

}
