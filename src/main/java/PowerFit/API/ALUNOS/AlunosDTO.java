package PowerFit.API.ALUNOS;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AlunosDTO {
    private Long ID;
    private String nome;
    private int idade;
    private String telefone;
    private String email;
}