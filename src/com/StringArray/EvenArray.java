package com.StringArray;

public class EvenArray {
	public static void main(String[] args) {
		int[] a= {12,32,54,76453,234,65,3245,65,3245,234,65,8,56};
		int count=0;
		
		for(int i=0;i<a.length;i++) {
			if(a[i]%2 ==0) {
				count++;
			
		
			
			}
		
			
		}
		System.out.println("total even no:"+count);
		System.out.println("Odd no: "+(a.length-count));
	}

}
