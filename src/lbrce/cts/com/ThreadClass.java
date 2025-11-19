package lbrce.cts.com;

public class ThreadClass extends Thread {
	public void run() {
		System.out.println("Hello this is the theread clss exmple");
		
	}
	public static void main(String args[]) {
		
	
	ThreadClass t=new ThreadClass();
	t.start();
	}
}

