package es.grise.upm.profundizacion.subscriptionService;

public class LocalUserDoesNotHaveNullEMailException extends RuntimeException{
    
    public LocalUserDoesNotHaveNullEMailException(String mensaje){
        super(mensaje);
    }
}