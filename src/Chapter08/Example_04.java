package Chapter08;

import java.util.Scanner;

public class Example_04 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("기본 공격력 입력 : ");
		int power = sc.nextInt();

		// 방법3 : 메서드 활용 방법
		System.out.println("전사의 스킬 : " + useSkill(new Warrior(), power));
		System.out.println("마법사의 스킬 : " + useSkill(new Mage(), power));

	}

	// -----------------------------------------------
	// 메서드(다형성 핵심)
	public static int useSkill(Character c, int dmg) {
		return c.attack(dmg);
		
	}// useSkill
	
}