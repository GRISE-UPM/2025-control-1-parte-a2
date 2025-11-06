package es.grise.upm.profundizacion.subscriptionService;

public class NullUserException extends RuntimeException {
    
    public NullUserException(String mensaje){
        super(mensaje);
    }
}
