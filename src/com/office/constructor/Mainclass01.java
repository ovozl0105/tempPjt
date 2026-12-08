package com.office.constructor;

public class Mainclass01 {
	
	public static void main(String[] args) {
		
		Student01 student1 = new Student01("홍길동", 1, 20, "computer");
		Student01 student2 = new Student01("박찬호", 1, 20, "baseball");
		
		student1.printInfo();
		student2.printInfo();
		
		Student01 student3 = new Student01("박세리", 1, 20, null);
		student3.printInfo();
		
		
		System.out.println(student2.name);	//O
		System.out.println(student2.grade);	//O
		// System.out.println(student2.age);   //X 
		// System.out.println(student2.major);	//X
		
		System.out.println(student2.getAge());
		System.out.println(student2.getMajor());
		
		
		student2.setAge(21, "9999");
		System.out.println(student2.getAge());
		
		// 학생의나의를 변경하는 권한 교장님만 할수 있다. 
	}

}
