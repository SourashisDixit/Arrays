package com.array;
//Identicaal Array means both array index and element are same
public class IdenticalArray {

	public static boolean check(int a[],int b[]) {
		if(a.length!=b.length) {
			return false;
		}
		
		for(int i=0;i<a.length;i++) {
			if(a[i]!=b[i]) {
				return false;
			}
		}
		return true;
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,2,3,4,};
		int b[]= {1,2,3,4};
		boolean res=check(a,b);
		System.out.println(res);

	}

}
