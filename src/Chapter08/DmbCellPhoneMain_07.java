package Chapter08;

public class DmbCellPhoneMain_07 {

	public static void main(String[] args) {
		
		//11 Java폰 블랙  ,초기화
		DmbCellPhone phone = new DmbCellPhone(11, "Java", "블랙");
		
		//상속받은 필드
		System.out.println("모델 : " + phone.model);
		System.out.println("색상 : " + phone.color);
		
		
		//자식클래스 필드
		System.out.println("채널 : " + phone.channel);
		
		
		//전화통화 구현
	}

}
