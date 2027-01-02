package Threads;

import collections.Console;

class ThreadPractice1 extends Thread{
	int id;
	ThreadPractice1(int id){
		this.id = id;
	}

	public void run(){
		try{
				Thread.sleep(5000);
		} catch(InterruptedException e){
			throw new RuntimeException();
		}
		Console.log("Thread %d is running%n", id);
	}
}

public class ThreadDemoUsingExtendsThreadClass {
	static void main(String[] args) {
		ThreadPractice1 t1 = new ThreadPractice1(1);
		t1.start();

		ThreadPractice1 t2 = new ThreadPractice1(2);
		t2.start();

		ThreadPractice1 t3 = new ThreadPractice1(3);
		t3.start();
	}
}
