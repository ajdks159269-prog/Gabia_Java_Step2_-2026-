package Chapter11;

class OutterRun {
	
	// 익명의 클래스는 Runnable 생각하면됨
	Runnable getRunnable(int i) {
		
		int num = 100;
		
		return new Runnable() {
			
			
			@Override
			public void run() {
				//num = 200;
				//i = 10;
				System.out.println(i);
				System.out.println(num);
			}// run
		};
		
	}// Runnable
	
}// OutterRunnable

public class AnontMousInnerMain_05 {

	public static void main(String[] args) {
		OutterRun out = new OutterRun();
		Runnable runnable = out.getRunnable(10);
		runnable.run();
		

	}

}
