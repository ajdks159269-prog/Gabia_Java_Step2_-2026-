package Chapter14.arrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInfoMain_05 {

	public static void main(String[] args) {
	
		// UserInfo 타입의 ArrayList -> arr
		ArrayList<UserInfo> arr = new ArrayList<UserInfo>();
		
		Scanner scan = new Scanner(System.in);
		
		
		
		while (true) {
			UserInfo in = new UserInfo();
			System.out.println("아이디 생성(Exit 입력시종료) : ");
			in.setId(scan.next());
			if (in.getId().equals("exit")) {
				System.out.println("프로그램 종료됩니다.");
				break;
			}
			System.out.println("비밀번호를 생성하세요.");
			in.setPwd(scan.nextInt());
			System.out.println(in.getId());
			System.out.println(in.getPwd());
			
		}
		
		
		

	}

}
