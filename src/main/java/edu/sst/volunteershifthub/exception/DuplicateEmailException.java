package edu.sst.volunteershifthub.exception;

/** Thrown when a contact email is already taken: maps to 409. */
public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String message) { super(message); }
}
