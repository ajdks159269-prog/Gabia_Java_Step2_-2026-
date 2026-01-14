package Chapter08;

import java.util.Scanner;

public class CalculatorMain_EX {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		
		
		// 방법1
		Example_01[] calculators = { new CalPlus(), new CalMinus() };
		
		/*
		Example calculators1 = new CalMinus() ;
		Example calculators2 = new CalMinus() ;
	    */
		
		System.out.println("정수 A를 입력하세요 : ");
		int a = s.nextInt();
		System.out.println("정수 B를 입력하세요 : ");
		int b = s.nextInt();
		
		for (Example_01 ca : calculators) {
			System.out.println(ca.getClass().getSimpleName() + " : " + ca.getResult(a, b));
		}
		System.out.println();
		
		
		// 방법2 : 메서드 활용 방법
		int plus = calc(new CalPlus(), a, b);
		System.out.println("두 수의 합 : " + plus);
		int minus = calc(new CalMinus(), a, b);
		System.out.println("두 수의 차 : " + minus);
		
		
		System.out.println();
		// 방법3 : 메서드 활용 방법
		System.out.println("두 수의 합 : " + calc(new CalPlus(),a, b));
		System.out.println("두 수의 차 : " + calc(new CalMinus(),a, b));
	
	}//main
	
	public static int calc(Example_01 p, int a, int b) {
		return 0;
	}
	
	

	
}
