package Chapter08;

public class ExampleMain_1 {

	public static void main(String[] args) {
		//객체생성
		Example_01 example = new CalPlus();
		
		Example_01 example2 = new CalMinus();
		//메서드
		example.getResult(20, 10);
		example2.getResult(20, 10);
		
		
		System.out.println(example.getResult(20, 10));
		System.out.println(example2.getResult(20, 10));
		

	}

}
