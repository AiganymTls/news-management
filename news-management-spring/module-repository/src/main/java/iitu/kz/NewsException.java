package iitu.kz;

public class NewsException extends RuntimeException {
    private final String errorMessage;
    private final int errorCode;

    public NewsException(String errorMessage, int errorCode) {
        super(errorMessage); // Call to the superclass constructor
        this.errorMessage = errorMessage;
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public int getErrorCode() {
        return errorCode;
    }
}