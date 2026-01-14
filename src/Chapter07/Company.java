package Chapter07;

public class Company {
	
	private static Company instance = new Company();
	
	//일반적인 객체생성
	public Company() {
		// TODO Auto-generated constructor stub
	}
	
	public static Company getInstance() {
		
		//예외처리 -> 생성됨 객체가 없으면 객체생성
		if (instance == null) {
			instance = new Company();
		}
		
		return instance;
	}
	

}
