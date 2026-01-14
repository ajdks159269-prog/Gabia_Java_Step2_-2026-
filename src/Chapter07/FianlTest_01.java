package Chapter07;

import javax.swing.JOptionPane;

public class FianlTest_01 {

	// 멤버변수
	// final : 재선언이 안됨 즉 읽기 전용
	private static final int MAX = 3; // < 상수값(변하지않는 정해진 값)

	public static void main(String[] args) {

		// 지역 변수
		int num = 0;
		num = 1;
		

		for (int i = 0; i < MAX; i++) {
			num = Integer.parseInt(JOptionPane.showInputDialog("값입력"));
			if (num > MAX) {
				System.out.println("3보다 큽니다.");
			} else {
				System.out.println("3보다 작습니다.");
			}//if
		}//for
	}

}
