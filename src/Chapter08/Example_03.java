package Chapter08;

import java.util.Scanner;

public class Example_03 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		 //배열선언[] 
		Character[] character = {new Warrior(), new Mage()};
		
		for(int i = 0; i<character.length; i++) {
			System.out.print("스탯을 입력하세요.");
			int power = sc.nextInt();
			System.out.println(character[i].getClass().getSimpleName()+"의 공격력은 "+character[i].attack(power)+ "입니다. ");
		
		}
		
		Character[] character2 = {new Warrior(), new Mage()};
		
		for (Character ch : character) {
			System.out.print("스탯을 입력하세요.");
			int power = sc.nextInt();
			System.out.println(ch.getClass().getSimpleName() + "의 공격력은 " + ch.attack(power) + "입니다. ");
		}
	}
	

}
