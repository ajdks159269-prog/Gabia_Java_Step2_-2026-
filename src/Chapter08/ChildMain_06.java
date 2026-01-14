package Chapter08;

public class ChildMain_06 {

	public static void main(String[] args) {
		//객체
		Child child = new Child();
		
		child.methid1(); // 부모꺼
		child.methid2(); // 자식꺼
		child.methid3(); // 자식꺼
		System.out.println();
		
		Parent parent1 = child;
		parent1.methid1(); // 부모꺼
		parent1.methid2(); // 자식꺼
		System.out.println();
		
		Parent parent2 = new Parent();
		parent2.methid1(); //부모꺼
		parent2.methid2(); //자식꺼
	}

}
