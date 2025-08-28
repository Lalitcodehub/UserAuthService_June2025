package lalit.com.userauthservice.Services;

import lalit.com.userauthservice.Models.User;
import org.antlr.v4.runtime.misc.Pair;


public interface IAuthService {
    User signUp(String userName,String email, String password, String Phone);
    Pair<User , String> login(String email, String password);
    Boolean validateToken(String token, Long userId);
}
