package Chapter08;

public class Car {
	//매개변수
	public int speed;
	
	//생성자
	
	//메서드
	public void speedUp() {
		speed += 1;
	}
		   //상수값
	public final void stop() {
		System.out.println("자동차가 멈춥니다.");
		speed = 0;
	}

}
