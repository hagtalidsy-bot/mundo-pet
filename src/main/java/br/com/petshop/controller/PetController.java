package br.com.petshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import br.com.petshop.model.Pet;
import br.com.petshop.model.Usuario;
import br.com.petshop.repository.PetRepository;
import br.com.petshop.repository.UsuarioRepository;
import br.com.petshop.service.AcessoService;
import jakarta.servlet.http.HttpSession;

@Controller
public class PetController {
    private final PetRepository pets; private final UsuarioRepository usuarios; private final AcessoService acesso;
    public PetController(PetRepository pets, UsuarioRepository usuarios, AcessoService acesso) { this.pets=pets; this.usuarios=usuarios; this.acesso=acesso; }
    @GetMapping("/pets") public String listar(HttpSession s, Model m) {
        String bloqueio=acesso.exigirPerfil(s,"CLIENTE"); if(bloqueio!=null)return bloqueio;
        Usuario u=acesso.usuarioLogado(s); m.addAttribute("pets",pets.findByCliente_Id(u.getId())); return "pets";
    }
    @PostMapping("/pets/salvar") public String salvar(@RequestParam String nome,@RequestParam String especie,@RequestParam(required=false) String raca,@RequestParam(required=false) Integer idade,HttpSession s,RedirectAttributes ra) {
        String bloqueio=acesso.exigirPerfil(s,"CLIENTE"); if(bloqueio!=null)return bloqueio;
        Usuario u=acesso.usuarioLogado(s); Pet p=new Pet(); p.setNome(nome.trim()); p.setEspecie(especie); p.setRaca(raca); p.setIdade(idade); p.setCliente(u); pets.save(p); ra.addFlashAttribute("mensagem","Pet cadastrado com sucesso."); return "redirect:/pets";
    }
    @PostMapping("/pets/excluir") public String excluir(@RequestParam Long id,HttpSession s,RedirectAttributes ra) {
        String bloqueio=acesso.exigirPerfil(s,"CLIENTE"); if(bloqueio!=null)return bloqueio;
        Usuario u=acesso.usuarioLogado(s); Pet p=pets.findByIdAndCliente_Id(id,u.getId()).orElse(null); if(p!=null)pets.delete(p); ra.addFlashAttribute("mensagem","Operação concluída."); return "redirect:/pets";
    }
}
