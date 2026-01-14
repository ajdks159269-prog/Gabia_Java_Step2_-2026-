package Chapter14.hashset;

import java.util.HashSet;
import java.util.Set;

public class SolDesMemberManager {

	// HashSet 공간을 이용해서 멤버정보를 관리
	private Set<SolDeskMember> members;
	// int[] attInt;

	// 생성자를 통해서 객체의 메모리 확보
	public SolDesMemberManager() {
		members = new HashSet<SolDeskMember>();
	}
	// 회원가입
	public void addMember(SolDeskMember member) {
		if (members.add(member)) {
			System.out.println(member.getMemberId() + "님의 회원 가입 완료.");
		} else {
			System.out.println(member.getMemberId() + "는(은) 이미 존재하는 아이디입니다.");
		}
	} // addMember
	
	// 출력
	public void showAIIMember() {
		
		for (SolDeskMember member : members) {
			System.out.println(member);
		}
	} // showAIIMember

}
