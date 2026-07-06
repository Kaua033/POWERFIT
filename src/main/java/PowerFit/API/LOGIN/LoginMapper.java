package PowerFit.API.LOGIN;

import org.springframework.stereotype.Component;

@Component
public class LoginMapper {

    public static LoginModel map(LoginDTO loginDTO) {
        LoginModel loginModel = new LoginModel();
        loginModel.setID(loginDTO.getID());
        loginModel.setUsername(loginDTO.getUsername());
        loginModel.setPassword(loginDTO.getPassword());
        loginModel.setNome(loginDTO.getNome());
        return loginModel;
    }

    public static LoginDTO map(LoginModel loginModel) {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setID(loginModel.getID());
        loginDTO.setUsername(loginModel.getUsername());
        loginDTO.setPassword(loginModel.getPassword());
        loginDTO.setNome(loginModel.getNome());
        return loginDTO;
    }
}
