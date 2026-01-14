package Chapter09;

public class Warrior extends GameCharacter{

	@Override
	protected void atack() {
		System.out.println("전사가 물리공격을 시전합니다.");
		
	}

	@Override
	protected void useUItimate() {
		System.out.println("전사가 스킬을 사용합니다.");
		
	}
	
	

}
