package Chapter10.Interface;

public class MyClassMain_04 {

	public static void main(String[] args) {
		
		Myclass mClass = new Myclass();
		
		// x클래스 타입
		X xclass = mClass;
		xclass.x();
		
		
		// y클래스타입
		Y yClass = mClass;
		yClass.y();
		
		
		// MyInterface 클래스 타입
		MyInterface iClass= mClass;
		iClass.myMethod();
		iClass.x();
		iClass.y();
	}

}
