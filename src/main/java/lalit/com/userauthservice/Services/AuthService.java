package lalit.com.userauthservice.Services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import lalit.com.userauthservice.Cleints.KafkaProducerClient;
import lalit.com.userauthservice.Configurations.BCryptPasswordEncoder1;
import lalit.com.userauthservice.DTO.EmailDTO;
import lalit.com.userauthservice.Exceptions.UserAlreadyExistException;
import lalit.com.userauthservice.Models.Session;
import lalit.com.userauthservice.Models.Status;
import lalit.com.userauthservice.Models.User;
import lalit.com.userauthservice.Repos.SessionRepository;
import lalit.com.userauthservice.Repos.UserRepository;
import org.antlr.v4.runtime.misc.Pair;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AuthService implements IAuthService {

     @Autowired
    private UserRepository userRepository;

     @Autowired
     private BCryptPasswordEncoder bCryptPasswordEncoder;

     @Autowired
     private SecretKey secretKey;

     @Autowired
     private SessionRepository sessionRepository;

     @Autowired
     private KafkaProducerClient kafkaProducerClient;

     @Autowired
     private ObjectMapper objectMapper;




    @Override
    public User signUp(String userName, String email, String password, String Phone) {
        Optional<User> useroptional = userRepository.findByEmail(email);
        if(useroptional.isPresent()){
            throw new UserAlreadyExistException("User Already Exist");
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(bCryptPasswordEncoder.encode(password));
        user.setPhone(Phone);
        user.setUsername(userName);
      try {
          EmailDTO emailDTO = new EmailDTO();
          emailDTO.setTo(email);
          emailDTO.setFrom("ahirelalit2000@gmail.com");
          emailDTO.setSubject("User Registration");
          emailDTO.setBody("Welcome " + userName);
          String message = objectMapper.writeValueAsString(emailDTO);
          kafkaProducerClient.sendMessage("SignUp", message);

      }catch (JsonProcessingException exception){
          throw new RuntimeException(exception.getMessage());
      }



        return userRepository.save(user);
    }

    @Override
    public Pair<User,String> login(String email, String password) {
        Optional<User> useroptional = userRepository.findByEmail(email);
        if(useroptional.isEmpty()){
            throw new UserAlreadyExistException("user not found please csign up first");
        }

        User user = useroptional.get();


        if(bCryptPasswordEncoder.matches(user.getPassword() ,password)){
            throw new UserAlreadyExistException("Password is not correct");
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("email", user.getEmail());
        claims.put("username", user.getUsername());
        claims.put("phone", user.getPhone());
        claims.put("iss" ,"scaler");
        long nowInSeconds = System.currentTimeMillis() / 1000;
        claims.put("iat", nowInSeconds);
        claims.put("exp", nowInSeconds + 100);

        claims.put("scope", user.getRoles());

        String token = Jwts.builder().claims(claims).signWith(secretKey).compact();

        Session session = new Session();
        session.setUser(user);
        session.setToken(token);
        session.setStatus(Status.ACTIVE);
        sessionRepository.save(session);

        return new Pair<User,String>(user,token);
    }

    @Override
    public Boolean validateToken(String token, Long userId) {

        Optional<Session> session = sessionRepository.findByTokenAndUser_Id(token,userId);
        if(session.isEmpty()){
            return false;
        }

        Session session1 = session.get();
        JwtParser jwtParser = Jwts.parser()
                .verifyWith(secretKey)
                .build();

        Claims claims = jwtParser.parseSignedClaims(token).getPayload();
        Long exp = claims.get("exp", Long.class); // in seconds
        Long current = System.currentTimeMillis() / 1000; // in seconds

        if (current > exp) {
            session1.setStatus(Status.INACTIVE);
            sessionRepository.save(session1);
            return false;
        }

        return true;
    }
}
