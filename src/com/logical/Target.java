package com.logical;

public class Target {
	public static void main(String[] args) {
		
	
	
	int[] arr= {1,2,4,5,5};
	int target=4;
	int index=0;
	
	for(int i=0;i<arr.length;i++) {
		if(arr[i]==target) {
			
			index=i;
			break;
		}
	}
if(index != -1) {
	System.out.println("target found at index: "+ index);
}
else {
	System.out.println("target not found ");
}
}}
