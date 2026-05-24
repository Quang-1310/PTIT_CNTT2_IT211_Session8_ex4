package ra.edu.ptit_cntt2_it211_session8_ex4.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message){
        super(message);
    }
}
