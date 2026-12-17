package com.demo.exception;

public class TrainerException extends Exception{
	public TrainerException(String msg) {
		super(msg);
	}
	public TrainerException(String msg,Throwable cause) {
		super(msg,cause);
	}
}
