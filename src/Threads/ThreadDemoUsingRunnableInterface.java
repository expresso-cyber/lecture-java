package Threads;

import collections.Console;

class ThreadPractice implements Runnable{
	int id;
	ThreadPractice(int id) {
		this.id = id;
	}

	public void run(){
		if (id == 1) {
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			}
			Console.log("Thread %d is running%n", id);

		} else if (id == 2) {
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			}
			Console.log("Thread %d is running%n", id);

		} else {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			}
			Console.log("Thread %d is running%n", id);
		}
	}
}

public class ThreadDemoUsingRunnableInterface {

	static void main(String[] args)  {
		ThreadPractice p1 = new ThreadPractice(1);
		ThreadPractice p2 = new ThreadPractice(2);
		ThreadPractice p3 = new ThreadPractice(3);

		Thread t1 = new Thread(p1);
		t1.start();
		Thread t2 = new Thread(p2);
		t2.start();
		Thread t3 = new Thread(p3);
		t3.start();
	}
}
