package com.array;

public class UniqueElementArray {
		public static void checkRepated(int arr[]) {
			
			for(int i=0;i<arr.length;i++) {
				int count=1;
				for(int j=i+1;j<arr.length;j++) {
					if(arr[i]==arr[j]&&arr[i]!=Integer.MIN_VALUE) {
						count++;
						arr[j]=Integer.MIN_VALUE;
						
					}
					
					
				}
				if(arr[i]!=Integer.MIN_VALUE&&count==1) {
					System.out.println(arr[i]+"---->"+count);
				}
			}
			
		}
		public static void main(String[] args) {
			// TODO Auto-generated method stub

			
			int arr[]= {1,2,3,1,4,5,7};
			checkRepated(arr);
		}

	}
		

