package Chapter09;

public class SmartPhone extends Phone{

	
	// 부모 클래스에서 
	public SmartPhone(String owner) {
		super(owner);
	}

	public void intersearch() {
		System.out.println("인터넷 검색을 합니다.");
	}
	
	
}
