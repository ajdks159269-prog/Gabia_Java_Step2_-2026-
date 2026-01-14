package Chapter08;
                    //자식
public class Child extends Parent{ //new Parent()

	@Override //덮어쓰기(우선권)
	public void methid2() {		
		System.out.println("Child - method2()");
	} 
	
	public void methid3() {		
		System.out.println("Child - method3()");
	} 
	
}
