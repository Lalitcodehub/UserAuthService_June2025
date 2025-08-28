package lalit.com.userauthservice.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ValidateTokenDTO {
    private String token;
    private Long userId;
}
