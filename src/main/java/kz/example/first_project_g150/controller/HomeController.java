package kz.example.first_project_g150.controller;

import jakarta.persistence.Id;
import kz.example.first_project_g150.model.IBUL;
import kz.example.first_project_g150.repository.IbulRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class HomeController {
private final IbulRepository ibulRepository;

    @GetMapping(value = "/")  //http://localhost:8080
    public String getHomePage (Model model){
        model.addAttribute("ibuls", ibulRepository.findAll());
        return "index";
    }
    @GetMapping(value = "/details/{id}")
    public String getIbul (Model model, @PathVariable Integer id) {
        model.addAttribute("ibul", ibulRepository.findById(id).get());
        return "details";
    }
    @PostMapping(value = "/add-ibul")
    public String addIBUL(IBUL ibul){
        ibulRepository.save(ibul);
        return "redirect:/";
    }
    @PostMapping(value = "/update-ibul")
    public String updateIBUL (IBUL ibul){
        ibulRepository.save(ibul);
        return "redirect:/";
    }
    @PostMapping(value = "/delete-ibul")
    public String deleteIBUL (@RequestParam int id){
        ibulRepository.deleteById(id);
        return "redirect:/";
    }
}
