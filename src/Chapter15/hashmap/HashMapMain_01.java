package Chapter15.hashmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapMain_01 {

	private static final Iterator<String> KeyInterator = null;
	private static final Iterator<String> KeyIterator = null;

	public static void main(String[] args) {

		Map<String, Integer> map = new HashMap<String, Integer>();

		map.put("김우진", 85);
		map.put("이수정", 90);
		map.put("박진영", 98);
		map.put("정하나", 75);
		System.out.println("총 Entry 수 : " + map.size());

		// 객체 찾기
		System.out.println("\n이수정 : " + map.get("이수정"));
		System.out.println();

		// 객체 키 모두 받기
		Set<String> KeySet = map.keySet();
		// iterator 라는 반복구조로 형변환
		Iterator<String> keyInteger = KeySet.iterator();

		while (KeyInterator.hasNext()) {
			String Key = KeyIterator.next();
			Integer value = map.get(Key);
			System.out.println(Key + " : " + value);
		} // while
		
		// 객체 삭제
		map.clear();
		
	}

}
