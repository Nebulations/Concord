package me.nebu.concord.config;

public class ConcordConfigException extends RuntimeException {

    private final String message;

    public ConcordConfigException(String message) {
        super(message);
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

}
