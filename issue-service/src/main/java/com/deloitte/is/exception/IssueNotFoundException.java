package com.deloitte.is.exception;

public class IssueNotFoundException extends Exception{
	private static final long serialVersionUID = 1L;

	public IssueNotFoundException(String message){
		super(message);
	}
}
