package Chapter09;


public abstract class Animal {
	
	public String Kind;
	
	public void breathe() {
		System.out.println("숨을 쉽니다.");
	}

	// 추상 메서드
	public abstract void sound();
		
	
}
