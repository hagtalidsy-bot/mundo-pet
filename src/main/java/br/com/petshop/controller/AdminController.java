package br.com.petshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import br.com.petshop.model.Usuario;
import br.com.petshop.repository.UsuarioRepository;
import br.com.petshop.service.AcessoService;
import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {
    private final UsuarioRepository usuarios; private final AcessoService acesso; private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
    public AdminController(UsuarioRepository u,AcessoService a){usuarios=u;acesso=a;}
    @GetMapping("/admin/usuarios") public String usuarios(HttpSession s,Model m){String b=acesso.exigirPerfil(s,"ADMIN");if(b!=null)return b;m.addAttribute("clientes",usuarios.findByPerfil("CLIENTE"));m.addAttribute("funcionarios",usuarios.findByPerfil("FUNCIONARIO"));return "admin-usuarios";}
    @PostMapping("/admin/funcionarios/salvar") public String funcionario(@RequestParam String nome,@RequestParam String email,@RequestParam String senha,HttpSession s,RedirectAttributes ra){String b=acesso.exigirPerfil(s,"ADMIN");if(b!=null)return b;String e=email.trim().toLowerCase();if(usuarios.existsByEmail(e)){ra.addFlashAttribute("erro","Este e-mail já está cadastrado.");return "redirect:/admin/usuarios";}Usuario u=new Usuario();u.setNome(nome);u.setEmail(e);u.setSenha(encoder.encode(senha));u.setPerfil("FUNCIONARIO");usuarios.save(u);ra.addFlashAttribute("mensagem","Funcionário cadastrado.");return "redirect:/admin/usuarios";}
}
