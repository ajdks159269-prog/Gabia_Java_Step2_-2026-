package Chapter12.wrapper;

public class IntegerMain_01 {

	public static void main(String[] args) {
		
		// int : 기본형 | Integer : 참조형
		Integer i = new Integer(100); // int i = 100;
		Integer num = 100; // 참조형 변수 선언함	(오토박싱)
		int iNum = num.intValue(); // 언박싱 : 클래스(참조형) -> 일반형
		
		int jNum = 200;
		
		
		// 언박싱(Integer -> int) -> 다운캐스팅
		int sum = iNum + jNum;
		System.out.println(sum);
		int total = num.intValue() + jNum;
		System.out.println(total);
		
		// 오토박싱(int -> Integer) -> 업캐스팅
		Integer x = jNum;
		Integer y = Integer.valueOf(jNum);
		System.out.println(x);
		System.out.println(y);
	
	}
	
	

}
