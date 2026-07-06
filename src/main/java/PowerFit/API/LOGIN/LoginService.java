package PowerFit.API.LOGIN;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {

    private final LoginRepository loginRepository;

    public LoginService(LoginRepository loginRepository) {
        this.loginRepository = loginRepository;
    }

    public LoginDTO autenticar(String username, String password) {
        Optional<LoginModel> usuario = loginRepository.findByUsername(username);
        if (usuario.isPresent() && usuario.get().getPassword().equals(password)) {
            return LoginMapper.map(usuario.get());
        }
        return null;
    }
}
