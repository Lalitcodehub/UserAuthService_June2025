package lalit.com.userauthservice.Exceptions;

public class UserAlreadyExistException extends RuntimeException{

    public  UserAlreadyExistException(String Message){
        super(Message);
    }

}
