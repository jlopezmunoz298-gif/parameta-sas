package org.project.parameta.parametasas.domain.exception;

import lombok.Getter;

@Getter
public class NotIsAdultException extends RuntimeException {

    private String message;
    private int code;
    public NotIsAdultException( String message) {
        this.message = message;
        this.code = 400;
    }
}
