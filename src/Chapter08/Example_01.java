package Chapter08;

public class Example_01 {

	// Example클래스를 만들고
	// getResult()함수=메서드를 정의하세요. 반환형은 정수.
	// 인자 두개(n1, n2)를 받고 -1(int)로 리턴하게 만듭니다.
	
	//메서드
	public int getResult(int n1, int n2) {
		return -1;
	}
	
	// CalPlus클래스를 만들어 Example클래스를 상속받으세요.
	// 오버라이딩을 이용하여 Example의 getResult()함수를
	// 인자로 받은 n1과 n2를 더해주는 함수로 만듭니다.
	
	// 물론 리턴값도 -1이면 안되겠죠??
	/*
	@Override
	public int getResult(int n1, int n2) {
		return n1 + n2;
	}
    */

	// CalMinus클래스를 만들어 Example클래스를 상속받으세요.
	// 오버라이딩을 이용하여 Example의 getResult()함수를
	// 인자로 받은 n1과 n2를 빼주는 함수로 만듭니다.
	
	
	/*
	@Override
	public int getResult(int n1, int n2) {
		return n1 - n2;
	}
	*/

	// Main에서 실행하여 아래와 같은 결과가 나오면 성공
	// CalPlus : 30
	// CalMinus : 10
	
	
	/*
	//객체생성
	Example example = new CalPlus();
	
	Example example2 = new CalMinus();
	//메서드
	example.getResult(20, 10);
	example2.getResult(20, 10);
	
	System.out.println(example2.getResult(20, 10));
	System.out.println(example.getResult(20, 10));
	*/
	
	
	
	
}
