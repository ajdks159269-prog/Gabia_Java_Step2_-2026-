package Chapter10.Interface;

public class SmartTelevision_03 {

	public static void main(String[] args) {
		
		SmartTelevision tv = new SmartTelevision();
		
		tv.turnOn();
		tv.setVolume(2);
		tv.turnOff();
		tv.search("www.naver.com");
		System.out.println();
		
		
		//Remote rc = new SmartTelevision();
		Remote rc = tv;
		rc.turnOn();
		rc.setVolume(5);
		rc.turnOff();
		// rc.search();
		System.out.println();
		
		Searchable sc = tv;
		sc.search("www.daum.net");
		
		//sc.turnOn();
		//sc.setVolume(0);
		//sc.turnOff()
	}

}
