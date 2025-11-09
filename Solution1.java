package com.array;

import java.util.Arrays;

public class Solution1 {


	    public static  int[] twoSum(int[] nums, int target) {
	        int[] b = new int[2];
	        int ind=0;
	        for (int i = 0; i < nums.length; i++) {
	            for (int j = i + 1; j < nums.length; j++) {
	                if (nums[i] + nums[j] == target) {
	                    b[ind++] = i;
	                    b[ind] = j;
	                    //return b;
	                    break;
	                }
	            }
	        }
	        
	        return b; 
	    }
	    
	    
	    
	    public static void main(String[] args) {
	    	
	    	int arr[]= { 2,7,11,15};
	    	int target=9;
	    	int [] res=twoSum(arr, 18);
	    	System.out.println(Arrays.toString(res));
			
		}
	}


