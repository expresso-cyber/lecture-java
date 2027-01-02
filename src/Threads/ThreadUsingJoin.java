package Threads;


import collections.Console;

class ThreadPractice2 extends Thread{
	int id;
	ThreadPractice2(String name, int id){
		super(name);
		this.id = id;
	}
	public void run(){
		if(id==1){
			try{
				Thread.sleep(4000);
			} catch(InterruptedException e){
				throw new RuntimeException();
			}
			Console.log(Thread.currentThread().getName());
			Console.log("Thread is Running.");

		} else if(id == 2){
			try{
				Thread.sleep(3000);
			} catch(InterruptedException e){
				throw new RuntimeException();
			}
			Console.log(Thread.currentThread().getName());
			Console.log("Thread is Running.");
		} else{
			try{
				Thread.sleep(5000);
			} catch(InterruptedException e){
				throw new RuntimeException();
			}
			Console.log(Thread.currentThread().getName());
			Console.log("Thread is Running.");
		}
//		Console.log("Current Thread is : %d%n");
	}
}

public class ThreadUsingJoin {
	static void main(String[] args) throws InterruptedException {
		System.out.println(Thread.currentThread().getName());

		ThreadPractice2 p1 = new ThreadPractice2("p1", 1);
		p1.start();

		ThreadPractice2 p2 = new ThreadPractice2("p2", 2);
		p2.start();

		ThreadPractice2 p3 = new ThreadPractice2("p3", 3);
		p3.start();

		p1.join();
		p2.join();
		System.out.println("continue");
		System.out.println(Thread.currentThread().getName());
		p3.join();

		System.out.println("continue");
		System.out.println(Thread.currentThread().getName());





	}
}
