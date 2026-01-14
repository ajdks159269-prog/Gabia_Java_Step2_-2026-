package Chapter08;
                     //상속받기
public class Student extends People{
	
	public int studentNo;
	
	
	public Student(String name, String phone, int studentNo) {
		//super(); //People() X
		super(name, phone); // People(String name, String phone)
		this.studentNo = studentNo;
	}
 
}
