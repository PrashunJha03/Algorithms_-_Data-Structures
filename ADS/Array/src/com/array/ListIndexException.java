package com.array;

public class ListIndexException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;

	public ListIndexException() {
		
	}
	
	public ListIndexException(String message) {
		super(message);
	}
	public ListIndexException(Throwable cause) {
		super(cause);
	}

}
