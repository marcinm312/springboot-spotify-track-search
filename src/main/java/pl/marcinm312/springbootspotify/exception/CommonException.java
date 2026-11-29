package pl.marcinm312.springbootspotify.exception;

public abstract class CommonException extends RuntimeException {

	protected CommonException(String message) {
		super(message);
	}

	protected CommonException(String message, Throwable cause) {
		super(message, cause);
	}

	public abstract int getHttpStatus();
}
