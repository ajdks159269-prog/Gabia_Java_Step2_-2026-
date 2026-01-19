package Chapter17;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class FileCopyMain_08 {

	public static void main(String[] args) {

		// 복사할 원본 파일
		String sourceFilePath = "source01.txt";
		// 버퍼 없이 복사할 파일
		String destFilePathWithoutBuffer = "dest_without_buffer.txt";
		// 버퍼를 사용하여 복사할 파일
		String destFilePathWithBuffer = "dest_with_buffer.txt";
		// 원본 파일 생성 코드(10MB의 데이터 생성)
		createTestFile(sourceFilePath, 1024 * 1024 * 10); // 10MB
		
		// 버퍼를 사용하지 않고 파일 복사
		long startTime = System.nanoTime(); // 복사 시작
	    copyWithoutBuffer(sourceFilePath,destFilePathWithoutBuffer);
		long endTime = System.nanoTime(); // 복사 끝
		long durationWithOutBuffer = endTime - startTime;
		System.out.println("버퍼 사용하지 않고 복사 시 소요 시간: " + durationWithOutBuffer / 1_000_000 + "ms");	
		
		// 버퍼를 사용하여 파일 복사
		startTime = System.nanoTime(); // 복사 시작
		copyWithBuffer(sourceFilePath,destFilePathWithBuffer);
		endTime = System.nanoTime(); // 복사 끝
		long durationWithBuffer = endTime - startTime;
		System.out.println("버퍼 사용하여 복사 시 소요 시간: " + durationWithBuffer / 1_000_000 + "ms");	
	} // main
	
	
	// 원본 파일 생성
	public static void createTestFile(String filePath, int sizeInBytes) {
		
		try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(filePath))) {
			
			byte[] data = new byte[sizeInBytes];
			bos.write(data);
			
		} catch (Exception e) {
			System.out.println("파일 생성 중 오류 발생 : " + e.getMessage());
		}	
	} // createTestFile

	// 버퍼 없이 복사
	public static void copyWithoutBuffer(String source, String dest) {

		try (FileInputStream fis = new FileInputStream(source); FileOutputStream fos = new FileOutputStream(dest)) {
			// FileInputStream 사용시 용량지정 가능
			byte[] buffer = new byte[1024];
			int byteRead;

			while ((byteRead = fis.read(buffer)) != -1) {
				// 1024KB씩 0부터 시작해서 내용을 복사 하여 파일에 저장
				fos.write(buffer, 0, byteRead);
			} //

		} catch (Exception e) {
			System.out.println("파일 복사 중 오류 발생 : " + e.getMessage());
		}

	} // 

	// 버퍼 사용하며 복사
	public static void copyWithBuffer(String source, String dest) {

		try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(source));
				BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(dest))) {
			
			// BufferedInputStream 사용시 용량지정 가능
			byte[] buffer = new byte[1024];
			int byteRead;
			// 원본 파일에서 데이터를 읽어 복사 파일에 쓰기
			while ((byteRead = bis.read(buffer)) != -1) {
				bos.write(buffer, 0, byteRead);
			} 
			System.out.println("파일이 성공적으로 복사되었습니다.");

		} catch (Exception e) {
			System.out.println("파일 복사 중 오류 발생 : " + e.getMessage());
		}

	}

}
