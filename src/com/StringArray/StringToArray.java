package com.StringArray;

public class StringToArray {
	public static void main(String[] args) {
		int[] rollno= {10,20,30,40};
		int length=rollno.length;
		
		/*for(int i=0;i<rollno.length;i++) {
			System.out.println(rollno[i]);
			
		}*/
		
		for(int i=length-1;i>=0;i--) {
			System.out.println(rollno[i]);
		}
	}

}
