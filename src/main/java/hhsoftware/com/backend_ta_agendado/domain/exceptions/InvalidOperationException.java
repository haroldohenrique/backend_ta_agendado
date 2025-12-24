package hhsoftware.com.backend_ta_agendado.domain.exceptions;

public class InvalidOperationException extends RuntimeException{
    public InvalidOperationException(String message){
        super(message);
    }
}
