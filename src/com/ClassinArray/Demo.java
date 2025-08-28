package com.ClassinArray;

public class Demo {
	public static void main(String[] args) {
		Student s=new Student(1,"Akshay");
		Student s1=new Student(2,"Aashish");
		Student s2=new Student(3,"Ajay");
		Student s3=new Student(4,"Sachin");
		Student s4=new Student(5,"Pravin");
		
		Student[] a= {s,s1,s2,s3,s4};
		
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
			
		}
	}

}
