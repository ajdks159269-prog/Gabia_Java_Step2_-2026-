package Chapter11;

class OutterRunnable {
	
	// class(heap)
	Runnable runnable = new Runnable() {
		
		@Override
		public void run() {
			System.out.println("Runnable이 구현된 익명의 클래스 변수");
		}
		
	};
	
}// OutterRunnable

public class AnontMousInnerMain_06 {

	public static void main(String[] args) {
		OutterRunnable out = new OutterRunnable();
		out.runnable.run();

	}

}
