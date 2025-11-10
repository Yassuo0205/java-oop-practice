package com.example.javaooppractice.exception;

/**
 * 当余额不足时抛出此异常
 */
public class InsufficientFundsException extends Exception{

	// 1.无参构造
	public InsufficientFundsException(){
		super();
	}

	//2.带消息的构造
	public InsufficientFundsException(String message){
		super(message);
	}

	//3.带消息和原因的构造
	public InsufficientFundsException(String message,Throwable cause){
		super(message,cause);
	}

	//4.带原因的构造
	public InsufficientFundsException(Throwable cause){
		super(cause);
	}


}
