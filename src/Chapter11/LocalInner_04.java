package Chapter11;

class Outter {
	
	// 외부 클래스 멤버변수
	int outNum = 100;
	static int sNum = 200;
	
	// class(X) 익명의 클래스 (클래스가 명확하게 없다.)
	Runnable getRunnable(int i) { // int i = final처리됨
		
		int num = 100; // final
		
		class MyRunnable implements Runnable {
			
			int localNum = 10; // class에서 사용하는 멤버변수

			@Override
			public void run() {
				//num = 200; // final
				//i = 100; // final
				
				System.out.println("num = " + num);
				System.out.println("localNum = " + localNum);
				System.out.println("outNum = " + outNum);
				System.out.println("(외부)outNum = " + outNum);
				
				System.out.println("(외부 Metaspace)sNum = " + Outter.sNum);
				
			}
			
		}// MyRunnable
		
		return new MyRunnable();
		
	}// getRunnable
}

public class LocalInner_04 {

	public static void main(String[] args) {
		Outter out = new Outter();
		Runnable runner = out.getRunnable(10);
		runner.run();

	}

}
