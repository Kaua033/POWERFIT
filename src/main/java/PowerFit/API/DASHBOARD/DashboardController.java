package PowerFit.API.DASHBOARD;

import PowerFit.API.ALUNOS.AlunosService;
import PowerFit.API.TREINADORES.treinadoresService;
import PowerFit.API.TREINOS.TreinosService;
import PowerFit.API.TREINOS.TreinosDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    private final AlunosService alunosService;
    private final treinadoresService treinadoresService;
    private final TreinosService treinosService;

    public DashboardController(AlunosService alunosService,
                               treinadoresService treinadoresService,
                               TreinosService treinosService) {
        this.alunosService = alunosService;
        this.treinadoresService = treinadoresService;
        this.treinosService = treinosService;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        int totalAlunos = alunosService.listar().size();
        int totalTreinadores = treinadoresService.listar().size();
        List<TreinosDTO> treinos = treinosService.listar();
        int totalTreinos = treinos.size();

        model.addAttribute("totalAlunos", totalAlunos);
        model.addAttribute("totalTreinadores", totalTreinadores);
        model.addAttribute("totalTreinos", totalTreinos);
        model.addAttribute("treinos", treinos);
        return "dashboard";
    }
}
