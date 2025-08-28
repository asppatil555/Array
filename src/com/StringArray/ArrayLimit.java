package com.StringArray;

public class ArrayLimit {
	public static void main(String[] args) {
		int[] idArray=new int[5];
		idArray[0]=101;
		
		idArray[3]=104;
		idArray[1]=102;
		idArray[2]=103;
		idArray[4]=105;
		for(int i=0;i<idArray.length;i++) {
			System.out.println("index is: "+i+"value is: "+ idArray[i]);
		}
	}

}
