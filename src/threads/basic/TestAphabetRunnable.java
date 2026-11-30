package threads.basic;

public class TestAphabetRunnable {
	public static void main(String[] args) {
		AlphabetRunnable Alpha1 = new AlphabetRunnable();
        AlphabetRunnable Alpha2 = new AlphabetRunnable();

        Thread T1 = new Thread(Alpha1, "Alpha1");
        Thread T2 = new Thread(Alpha2, "Alpha2");

        T1.start();
        T2.start();
        
	}

}
