package Chapter19;

public class TreadMultiMain_06 {

	public static void main(String[] args) {

		// Multi Thread
		TreadMulti_05 t1 = new TreadMulti_05();
		TreadMulti_06 t2 = new TreadMulti_06();

		t1.start();
		t2.start();

	}

}
