package com.office.constructor;

public class Student {
	
	// 속성 전역변수, 어디서나 다 쓸수있음 (Global)
	String name;	// null
	int grade;		// 0
	int age;		// 0
	String major;	// null
	
	// 생성자 오버로딩(overloading, 과적) - 매개 변수를 다르게 하자! 
	
//	public Student() {
//
//	}
	
	public Student(String name, int grade, int age, String major) {
		System.out.println("constructor");
	// 지역변수 (Local)
		this.name = name;
		this.grade = grade;
		this.age = age;
		this.major = major;
		
	}
	
	public Student(String n) {
		
		this.name = name;

	}
	
	// 디폴트 생성자(Default Constructor)
//	public Student() {
	// 	TODO Auto-generated constructor stub 
//	}
	
	// 기능
	public int pintInfo(int classNo) { //선언부
		System.out.println(classNo + "반 학생 정보");
		System.out.println("Name: "  + name);
		System.out.println("Grade: " + grade);
		System.out.println("Age: " + age);
		System.out.println("Major: " + major);
		
		// 데이터를 반환 
		return 10;
		
	}
	
	// 접근 제한자(제어자)
	// public : 공개 
	// default  : 같은 패키지 안에 있는 클래스인 경우에만 공개
	// protected : 상속관계에 있을 때만 공개 
	// private: 비공개
	
	// 메서드 이름: 동사 + 목적어
	// () : 파라미터 받는곳
	// { ... } : 메서드 실행 구문
	// void : 반환되는 데이터의 타입
	
}
