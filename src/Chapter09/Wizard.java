package Chapter09;

public class Wizard extends GameCharacter{

	@Override
	protected void atack() {
		System.out.println("마법사가 마법공격을 시전합니다.");
		
	}

	@Override
	protected void useUItimate() {
		System.out.println("마법사가 버프스킬을 사용합니다.");
		
	}

}

