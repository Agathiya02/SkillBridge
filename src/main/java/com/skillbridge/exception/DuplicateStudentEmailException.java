package com.skillbridge.exception;

public class DuplicateStudentEmailException extends RuntimeException
{
	public DuplicateStudentEmailException(String message)
	{
		super(message);
	}
}
