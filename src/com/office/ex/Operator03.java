package com.office.ex;

public class Operator03 {
	
	public static void main(String[] args) {
	
		/*
		 * 3. 비교 연산자: 크다 작다 같다 같지않다 등을 연산하는 연산자 입니다.
		 * 					>,	>=,	<, <=, ==, !=
		 */
		int num1 = 10;
		int num2 = 20;
		
		System.out.println("num1 > num2 : " + (num1 > num2)); // false
		System.out.println("num1 >= num2 : " + (num1 >= num2)); // false
		System.out.println("num1 < num2 : " + (num1 < num2)); // true
		System.out.println("num1 <= num2 : " + (num1 <= num2)); // true
		System.out.println("num1 == num2 : " + (num1 == num2)); // false
		System.out.println("num1 != num2 : " + (num1 != num2)); // true
		
		System.out.println(!!!true);
		
		float num3 = 0.1f;
		double num4 = 0.1; 
		System.out.println("num3 > num4 : " + (num3 > num4)); // true
		System.out.println("num3 >= num4 : " + (num3 >= num4)); // true
		System.out.println("num3 < num4 : " + (num3 < num4)); // false
		System.out.println("num3 <= num4 : " + (num3 <= num4)); // false
		System.out.println("num3 == num4 : " + (num3 == num4)); // false
		System.out.println("num3 != num4 : " + (num3 != num4)); // true
		
		// 문자열 비교
		String str1 = "Hello";
		String str2 = "Hello";
		System.out.println("str1 == str2 : " + (str1 == str2)); // true 
		
		String str4 = new String("Hello");
		String str5 = new String("Hello");
		System.out.println("str4 == str5 : " + (str4 == str5)); // false  * 서로 메모리주소가 틀려서 나오는 결과 
		
		// == 
		System.out.println(str4.equals(str5)); //true (액면상의 무늬가 같은지 확인하는 equals를 쓰도록 하자)
		
		// !=
		System.out.println(!str4.equals(str5)); //false (같지 않다고 할때는 앞에 (!) 부정 연산자를 달아주자)
		
		
		
		
	}

}
