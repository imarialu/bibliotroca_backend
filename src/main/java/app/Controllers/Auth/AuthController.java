package app.Controllers.Auth;

import app.DTO.Auth.AuthDTO;
import app.DTO.Token.TokenDTO;
import app.Models.Usuario.Usuario;
import app.Services.Infra.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthDTO auth){
        var usernamePassword = new UsernamePasswordAuthenticationToken(auth.login(), auth.password());
        var authenticate = authenticationManager.authenticate(usernamePassword);

        var token = tokenService.generateToken((Usuario) authenticate.getPrincipal());

        return ResponseEntity.ok(new TokenDTO(token));
    }

}
