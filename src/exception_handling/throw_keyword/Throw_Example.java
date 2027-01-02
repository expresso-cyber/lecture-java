package exception_handling.throw_keyword;

import collections.Console;

import java.io.IOException;

public class Throw_Example {

	// creating our own exception
	class ZeroNotAllowedException extends RuntimeException{
		ZeroNotAllowedException(String msg){
			super(msg);
		}
	}

	static void main(String[] args) {
		int age = 0;
//		if(age==0){
//			// Throwing Inbuilt exception
//			throw new ArithmeticException("Zero is not allowed");
//		}

		// catching the thrown exception using try/catch

		try{
			if(age==0){
				throw new ArithmeticException("Zero is not allowed!");
			}
		} catch(ZeroNotAllowedException e){
			Console.log(e.getMessage());
		}
	}
}
