package threads.basic;

public class AlphabetRunnable implements Runnable {

	@Override
	public void run() {
		for (char a='A';a<='Z';a++) {
			System.out.println(a);
			try {
                Thread.sleep(10); 
            } catch (InterruptedException e) {
                
                Thread.currentThread().interrupt();
            }
        }
        System.out.print("\n");
		}
	}


