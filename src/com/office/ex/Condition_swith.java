package com.office.ex;

import java.util.Scanner;

public class Condition_swith {
	public static void main(String[] args) {
		
		/* 
		 * 제어문 -> 조건문 -> switch ~ case문 : 다중 비교
		 */
		
		/*
		 * NORNAL: 가입기간 5년 이하 
		 * VIP: 가입기간 5년 초과 10년 이하
		 * VVIP: 가입기간 10년 초과
		 */
		
		String userGrade = "VIP";
		
		/*
		if(userGrade.equals("NORMAL")) {
			System.out.println("가입기간 5년 이하");
			
		} else if (userGrade.equals("VIP")) {
			System.out.println("가입기간 5년 초과 10년 이하");
		
		} else if (userGrade.equals("VVIP")) {
			System.out.println("가입기간 10년 초과");
		
		}
		*/
		
		switch(userGrade) {
		case "NORMAL":
			System.out.println("가입기간 5년 이하");
			break;
		case "VIP":
			System.out.println("가입기간 5년 초과 10년 이하");
			break;
		case "VVIP":
			System.out.println("가입기간 10년 초과");
			System.out.println("크루즈여행권증정!!");
			break;
		default: //default (옵션,있어도그만 없어도 그만) 관례적으로는 맨 마지막에 사용하고 break;를 사용하지 않아도 된다  
			System.out.println("나머지 경우");
			// break;를 넣지 않으면 VIP,VVIP 둘다 표시 된다 주의 할 것
	
		}
		
		/*
		 * 사용자가 1번을 선택하면 'saving mode'
		 * 사용자가 2번을 선택하면 'shutdown'
		 * 사용자가 3번을 선택하면 'restart'
		 */
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Select the system mode you want.");
		System.out.println("1. Power saving mode");
		System.out.println("2. shutdown");
		System.out.println("3. restart");
		
		int sstCtlNum = scanner.nextInt();
		
		switch (sstCtlNum) {
		case 1: 			// Power saving mode
			System.out.println("do - Power saving mode");
			break;
		
		case 2: 			// System shutdown
			System.out.println("do - shutdown");
			break;
		
		case 3: 			// System restart
			System.out.println("do - restart");
			break;
		
		}
		// case 에는 상수만 넣을 수 있다. 변수,더블,플롯은 넣을 수 없다 변수인 경우 (final int NUM - 1;) 상수처리를 해야 한다
		// 리터럴 상수 'A' 는 가능 
		// case 2
		// case 3 중첩해서 사용 하는 경우도 있다.
		
		scanner.close();
			
		
	}

}
