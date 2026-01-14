package Chapter09;

public class CarMain_05 {

	public static void main(String[] args) {
		
		AICar car = new AICar();
		
		car.startCar();
		car.drive();
		car.stop();
		car.turnOff();
		 
		System.out.println();
		
		car.run(); //밑에 정보가 run에 들어가있음
		/*
		public final void run() {
			 startCar();
			 drive();
			 stop();
			 turnOff();
		}
		*/
	}

}
