package Chapter08;

public class Manager extends Employee{

	String departent;
	
	//생성자
	public Manager(String name, int salary, String departent) {
		super(name, salary); //부모클래스 생성자
		this.departent = departent;
	
	
	}

	@Override
	public void work() {
		System.out.println(name + " 팀장이 " + departent + "부서를 관리하고 있습니다.");
	
	}
	
	//일반 메서드
	public void approveLeave(String employeeName) {
		System.out.println(name + " 팀장이 " + employeeName + "부서의 휴가를 승인했습니다.");
	}
	
	
}
