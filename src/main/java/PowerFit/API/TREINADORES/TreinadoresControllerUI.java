package PowerFit.API.TREINADORES;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/treinadores")
public class TreinadoresControllerUI {

    private final treinadoresService treinadoresService;

    public TreinadoresControllerUI(treinadoresService treinadoresService) {
        this.treinadoresService = treinadoresService;
    }

    @GetMapping
    public String listaT(Model model) {
        List<TreinadoresDTO> treinadoresDTOS = treinadoresService.listar();
        model.addAttribute("treinadores", treinadoresDTOS);
        model.addAttribute("treinador", new TreinadoresDTO());
        return "TREINADORES";
    }

    @PostMapping("/criar")
    public String criar(@ModelAttribute TreinadoresDTO treinador, RedirectAttributes redirect) {
        try {
            treinadoresService.CRIAR(treinador);
            redirect.addFlashAttribute("sucesso", "Treinador cadastrado!");
        } catch (Exception e) {
            redirect.addFlashAttribute("erro", "Erro: " + e.getMessage());
        }
        return "redirect:/treinadores";
    }
}
