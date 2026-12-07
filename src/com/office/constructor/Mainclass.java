package com.office.constructor;

public class Mainclass {
	
	public static void main(String[] args) {
		
		
		//홍길동
		Student student1 = new Student("홍길동", 1, 20, "computer");

//		student1.name = "홍길동";
//		student1.grade = 1;
//		student1.age = 20;
//		student1.major = "computer";
		
		
		// 박찬호
		Student student2 = new Student("박찬호", 1, 20, "Baseball");
		
		// 박세리
		Student student3 = new Student("박세리", 1, 20, "Golf");
		

		student1.pintInfo(1);
		student2.pintInfo(2);
		student3.pintInfo(5);
		
	//	new Student(); 매개변수가 하나라도 생성 되었다면, 디폴트 생성자는 생성되지 않는다 
	//	new Student("홍길동");
	//	new Student("홍길동", 1, 20, "computer");
	
		
		Student student4 = new Student("강호동", 1, 20, "씨름");
		int rst = student4.pintInfo(4); //호출부 선언부에서 반환되는 데이터를 반드시 받을 의무는 없다. 
		System.out.println("rst: " + rst);
		// 강호동
		// 1 
		// 20
		// 씨름
		// student4.name = "";
		

		
		
	}  

}
