package com.array;

public class MissingArrayWithoutFormula {

	public static void main(String[] args) {
		
int arr[]= {1,2,5};
int max=Integer.MIN_VALUE;
for(int i=0;i<arr.length;i++) {
	if(arr[i]>max) {
		max=arr[i];
		
	}
	
	
}
for(int i=1;i<=max;i++) {
	boolean found=false;
	for(int j=0;j<arr.length;j++) {
		if(arr[j]==i) {
			found=true;
			break;
		}
	}
	if(!found) {
		System.out.println("Missing Number is :"+i);
	}
}



	}

}
