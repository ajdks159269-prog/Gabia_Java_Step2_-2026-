package Chapter07;

import java.util.Scanner;

import Chapter08.A_03;

public class Tour_04 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.println("관광객 수 : ");
		int n = scan.nextInt();
		
		
		// 초기화를 통해서 참조 메모리 확보(Guide의 객체 갯수)
		//guide.guest[0] ~ guide.guest[4]
		Guide guide = new Guide(n);
		
		System.out.println();
		System.out.println("관광객 등록");
		//이름 성별 
		
		for(int i = 0; i < n; i++) {
			System.out.println("이름을 입력하세요 : ");
			guide.guest[i].setName(scan.next());
			System.out.println("성별을 입력하세요 : ");
			guide.guest[i].setGender(scan.next());
			
		}// for
			
			
		System.out.println();
		
		//while
		while(true) {
			System.out.println("1. 관광객 정보");
			System.out.println("2. 목적지 변경");
			System.out.println("3. 종료");
			System.out.print("선택>> ");
			
			int select = scan.nextInt();
			
			switch (select) {
			case 1: 
				for(int i = 0; i < n; i++) {
					System.out.println((i+1) + 	". 이름 : " + guide.guest[i].getName());
					System.out.println((i+1) + 	". 성별 : " + guide.guest[i].getGender());
					System.out.println((i+1) + 	". 목적지 : " + Guide.getPoint());
				}	
				break;
			case 2:
				System.out.println("어디로 변경하시겠습니까? ");
				Guide.point = scan.next();
				System.out.println(Guide.point + "로 목적지가 변경되었습니다.");
				
				System.out.println("============================================");
				break;
			case 3:
				System.out.println("종료");
				break;
				
				
			
			/*
			while(true) {
			    System.out.println("1. 관광객 정보");
			    System.out.println("2. 목적지 변경");
			    System.out.println("3. 종료");
			    System.out.print("선택>> ");
			    
			    int choice = scanner.nextInt();
			    
			    if(choice == 1) {
			        // 관광객 정보 처리
			        System.out.println("관광객 정보를 조회합니다.");
			    } else if(choice == 2) {
			        // 목적지 변경 처리
			        System.out.println("목적지를 변경합니다.");
			    } else if(choice == 3) {
			        // 종료
			        System.out.println("프로그램을 종료합니다.");
			        break;
			    } else {
			        System.out.println("잘못된 선택입니다. 다시 선택해주세요.");
			    if */ 
			}// switch	
		}//while
	}//main
			
			
					
		
		
		
		
		
		
			
		
		
		
			
			

			
		
		/* 이름
		for(int i = 0; i < n; i++) {
		System.out.println((i+1) + 	". 이름 : ");
		String name = scan.next();
		guide.guest[i].setName(name);
		*/
		
		/* 성별
		for(int i = 0; i < n; i++) {
		System.out.println((i+1) + ". 성별 : ");
		String name = scan.next();
		guide.guest[i].setGender(gender);
		*/
		
		
	

}
