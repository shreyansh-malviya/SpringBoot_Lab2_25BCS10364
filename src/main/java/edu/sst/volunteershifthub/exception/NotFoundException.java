package edu.sst.volunteershifthub.exception;

/** Thrown when a record or an owner cannot be found: maps to 404. */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) { super(message); }
}
