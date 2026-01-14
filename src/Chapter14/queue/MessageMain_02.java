package Chapter14.queue;

import java.util.LinkedList;
import java.util.Queue;

public class MessageMain_02 {

	public static void main(String[] args) {

		Queue<Message> messageQueue = new LinkedList<Message>();

		Message lee = new Message("sendMail", "이호준");
		messageQueue.offer(lee);
		messageQueue.offer(new Message("sendSNS", "김지영"));
		messageQueue.offer(new Message("sendKakaotalk", "김민주"));

		while (!messageQueue.isEmpty()) {
			Message mesage = messageQueue.poll(); // 출력 Queue -> 선입선출

			switch (mesage.command) {
			case "sendMail": {
				System.out.println(mesage.to + "님에게 메세지를 보냈습니다.");
				break;
			}
			case "sendSNS": {
				System.out.println(mesage.to + "님에게 메세지를 보냈습니다.");
				break;
			}
			case "sendKakaotalk": {
				System.out.println(mesage.to + "님에게 메세지를 보냈습니다.");
				break;
			}

			}

		}

	}
}
