package Chapter08;

public class Washer extends Appliance{
	
	public Washer(String brand) {
		super(brand);
	}

	@Override
	void turnOn() {
		super.turnOn();
		System.out.println("세탁을 시작합니다.");
	}
	
	
	
	
}
