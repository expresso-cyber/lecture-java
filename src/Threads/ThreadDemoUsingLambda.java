package Threads;

import collections.Console;

public class ThreadDemoUsingLambda {
	static void main(String[] args) {
		Thread t1 = new Thread(() -> {
			try{
				Thread.sleep(6000);
			} catch(InterruptedException e){
				 throw new RuntimeException();
			}
			Console.log("Thread 1 is running");
		});

		Thread t2 = new Thread(() -> {
			try{
				Thread.sleep(1000);
			} catch(InterruptedException e){
				throw new RuntimeException();
			}
			Console.log("Thread 2 is running");
		});

		Thread t3 = new Thread(() -> {
			try{
				Thread.sleep(2000);
			} catch(InterruptedException e){
				throw new RuntimeException();
			}
			Console.log("Thread 3 is running");
		});

		t1.start();
		t2.start();
		t3.start();
	}
}
