package PowerFit.API.LOGIN;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/login")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO, HttpSession session) {
        LoginDTO usuario = loginService.autenticar(loginDTO.getUsername(), loginDTO.getPassword());
        if (usuario != null) {
            session.setAttribute("usuarioLogado", usuario);
            return ResponseEntity.ok(usuario);
        }
        return ResponseEntity.status(401).body("Usuário ou senha inválidos");
    }
}
