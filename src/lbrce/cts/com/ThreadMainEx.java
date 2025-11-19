package lbrce.cts.com;


	class MyThread extends Thread {
	    public void run() {
	        for (int i = 1; i <= 5; i++) {
	            System.out.println("Thread running: " + i);
	            try {
	                Thread.sleep(500); // pause for half a second
	            } catch (InterruptedException e) {
	                System.out.println(e);
	            }
	        }
	    }
	}

	public class ThreadMainEx {
	    public static void main(String[] args) {
	        MyThread t1 = new MyThread(); // create thread object
	        t1.start(); // start new thread (calls run() internally)
             
	        for (int i = 1; i <= 5; i++) {
	            System.out.println("Main thread: " + i);
	            try {
	                Thread.sleep(500);
	            } catch (InterruptedException e) {
	                System.out.println(e);
	            }
	        }
	    }
	}
