package Chapter09;

public class ComputerMain_01 {

	public static void main(String[] args) {
		
		//추상 클래스는 객체를 만들수 없다.
		//Computer c1 = new Computer(); // 객체생성
		//Computer c2 = new NoteBook();
		
		Computer c3 = new DeskTop();
		Computer c4 = new MyNoteBook();
		
		c3.typing(); //DeskTop
		c3.display(); //DeskTop
		c4.display(); //NoteBook
		c4.typing(); //MyNoteBook
		
		
	}

}
