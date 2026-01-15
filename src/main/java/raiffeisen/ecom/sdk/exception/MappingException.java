package raiffeisen.ecom.sdk.exception;

public class MappingException extends Exception{
    public MappingException(String message, Object... objects) {
        super(String.format(message, objects));
    }

    public MappingException(String message, Throwable cause, Object... objects) {
        super(String.format(message, objects), cause);
    }
}
