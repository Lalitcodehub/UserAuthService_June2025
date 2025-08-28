package lalit.com.userauthservice.Controller;

import lalit.com.userauthservice.DTO.LoginDTO;
import lalit.com.userauthservice.DTO.SignUpDTO;
import lalit.com.userauthservice.DTO.UserDTO;
import lalit.com.userauthservice.DTO.ValidateTokenDTO;
import lalit.com.userauthservice.Models.User;
import lalit.com.userauthservice.Services.IAuthService;
import org.antlr.v4.runtime.misc.Pair;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private IAuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<UserDTO> signup(@RequestBody SignUpDTO signUpDTO) {
       User user= authService.signUp(signUpDTO.getUsername(), signUpDTO.getEmail(), signUpDTO.getPassword() ,signUpDTO.getPhone());
        UserDTO udto = from(user);
        return new ResponseEntity<UserDTO>(udto , HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<UserDTO> login(@RequestBody LoginDTO loginDTO) {
        Pair<User,String> user = authService.login(loginDTO.getEmail() , loginDTO.getPassword());
        UserDTO udto = from(user.a);
        MultiValueMap<String,String> headers = new LinkedMultiValueMap<>();
        headers.add(HttpHeaders.SET_COOKIE,user.b);
        return new ResponseEntity<UserDTO>(udto,headers, HttpStatus.CREATED);
    }

    @PostMapping("/validated")
    public ResponseEntity<Boolean> validateToken(@RequestBody ValidateTokenDTO loginDTO) {
        Boolean b = authService.validateToken(loginDTO.getToken() , loginDTO.getUserId());
        return new ResponseEntity<Boolean>(b, HttpStatus.CREATED);
    }



    private UserDTO from(User user){
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setUsername(user.getUsername());
        user.setPhone(user.getPhone());
        userDTO.setPassword(user.getPassword());
        return userDTO;
    }





}
