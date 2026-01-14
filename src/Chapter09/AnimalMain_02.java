package Chapter09;

public class AnimalMain_02 {

	public static void main(String[] args) {
		
		Dog dog = new Dog();
		Cat cat = new Cat();
		dog.sound();
		cat.sound();
		
		System.out.println();
		
		AnimalSound(new Cat());
		AnimalSound(new Cat());
	}

	//animalSound 메서드 만들어서 사용
	public static void AnimalSound(Animal a) {
		a.sound();
	}
}
