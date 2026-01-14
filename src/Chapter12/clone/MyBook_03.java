package Chapter12.clone;

class Book implements Cloneable{
	
	String title;

	
	
	
	public Book(String string) {
		// TODO Auto-generated constructor stub
	}


	public String getTitle() {
		return title;
	}

	
	public void setTitle(String title) {
		this.title = title;
	}


	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}


	@Override
	public String toString() {
		return title;
	}
	

	
}// Book

public class MyBook_03 {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		
		Book book1 = new Book("자바");
		System.out.println(book1);
		Book book2 = (Book)book1.clone();
		System.out.println(book2);
		
		book2.setTitle("오라클");
		System.out.println(book2);
		
		

	}

}
