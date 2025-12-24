package hhsoftware.com.backend_ta_agendado.domain.exceptions;

public class HorarioOcupadoException extends RuntimeException{
    public HorarioOcupadoException(String message){
        super(message);
    }
}
