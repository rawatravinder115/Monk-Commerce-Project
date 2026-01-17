package monk.commerce.project.exception;

import org.springframework.http.HttpStatus;

// CustomErrorException.java
public class CustomErrorException extends RuntimeException {
    private HttpStatus status;
    private String details;

    public CustomErrorException(String message, HttpStatus status, String details) {
        super(message);
        this.status = status;
        this.details = details;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getDetails() {
        return details;
    }
}
