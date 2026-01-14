package Chapter08;

public class DriverMain_10 {

	public static void main(String[] args) {
		// Driver 객체 생성
		Driver driver = new Driver();
		Vehicle vehicleBus = new Bus();
		driver.driver(vehicleBus); 
		driver.driver(new Bus()); // driver.driver(vehicleBus());
		
		System.out.println();
		
	
		
		Taxi taxi = new Taxi();
		taxi.run();
//		Vehicle vehicleTaxi = new Taxi();
//		vehicleTaxi.run();
		driver.driver(new Taxi());
		
	}

}
