package PowerFit.API.TREINOS;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/treinos")
public class TreinosControllerUI {

    private final TreinosService treinosService;

    public TreinosControllerUI(TreinosService treinosService) {
        this.treinosService = treinosService;
    }

    @GetMapping
    public String listar(Model model) {
        List<TreinosDTO> treinos = treinosService.listar();
        model.addAttribute("treinos", treinos);
        model.addAttribute("treino", new TreinosDTO());
        return "TREINOS";
    }

    @PostMapping("/criar")
    public String criar(@ModelAttribute TreinosDTO treino, RedirectAttributes redirect) {
        try {
            treinosService.criar(treino);
            redirect.addFlashAttribute("sucesso", "Treino cadastrado!");
        } catch (Exception e) {
            redirect.addFlashAttribute("erro", "Erro: " + e.getMessage());
        }
        return "redirect:/treinos";
    }
}
