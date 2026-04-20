package raffaele.U5_w2_d5.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import raffaele.U5_w2_d5.payload.LoginDTO;
import raffaele.U5_w2_d5.payload.LoginRespDTO;
import raffaele.U5_w2_d5.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/login")
    public LoginRespDTO login(@RequestBody LoginDTO body){
        return new LoginRespDTO(this.authService.checkcredenziali(body));
    }
}
