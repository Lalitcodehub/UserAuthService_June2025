package lalit.com.userauthservice.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpDTO {
    private String username;
    private String password;
    private String email;
    private String phone;

}
