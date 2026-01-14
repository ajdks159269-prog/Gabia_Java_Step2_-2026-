package Chapter08;

public class Employee {
	
	String name;
	int salary;
	
	
	public Employee(String name, int salary) {
		super();
		this.name = name;
		this.salary = salary;
	}
	
	//메서드 만드는것
	public void work() {
		System.out.println(name + " 직원이 일하고 있습니다.");
	}
	
	//메서드
	public void getInfo() {
		System.out.println("이름 : " + name + ", 연봉 : " + salary + "만원");
	}

}
