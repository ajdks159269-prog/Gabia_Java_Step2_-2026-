package Chapter08;

public class CompanyMain_09 {

	public static void main(String[] args) {
		
		// Employee 객체 생성 후 메서드 사용
		Employee employee = new Employee("김직원", 4000);
		employee.getInfo();
		employee.work();
		
	
		
		System.out.println();
		// Manger 객체 생성 후 메서드 사용
		Manager manager = new Manager("빅관리자", 5000, "영업");
		manager.work();
		manager.getInfo();
		manager.approveLeave("김직원");
		
		
		System.out.println();
		// 상속개념이 보이게 객체 생성 후 메서드 사용 (Employee와 Manager 교집합 가능만 )
		Employee emp2 = new Manager("김팀장", 5500, "개발");
		emp2.work();
		emp2.getInfo();
		//emp2.approveLeave();	// 컴파일 에러(객체의 주체 Employee 타입으로 간주으로 )
		
		

	}

}
