package lalit.com.userauthservice.Controller;

import lalit.com.userauthservice.DTO.UserDTO;
import lalit.com.userauthservice.Models.User;
import lalit.com.userauthservice.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    UserService userService;
    
    @GetMapping("/users/{Id}")
    public UserDTO getUserDetails(@PathVariable Long Id) {
        User user = userService.getUserDetails(Id);
        return from(user);
    }

    public UserDTO from(User user) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setUsername(user.getUsername());
        return userDTO;
    }
}
