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
public class AcessoController {
    private final UsuarioRepository usuarios;
    private final AcessoService acesso;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    public AcessoController(UsuarioRepository usuarios, AcessoService acesso) { this.usuarios = usuarios; this.acesso = acesso; }

    @GetMapping("/")
    public String inicio(HttpSession session, Model model) {
        Usuario u = acesso.usuarioLogado(session);
        if (u == null) return "index";
        model.addAttribute("usuario", u);
        return switch (u.getPerfil()) {
            case "ADMIN" -> "admin";
            case "FUNCIONARIO" -> "funcionario";
            default -> "cliente";
        };
    }
    @GetMapping("/login") public String login() { return "login"; }
    @PostMapping("/login")
    public String entrar(@RequestParam String email, @RequestParam String senha, HttpSession session, RedirectAttributes ra) {
        Usuario u = usuarios.findByEmail(email.trim().toLowerCase()).orElse(null);
        if (u == null || !encoder.matches(senha, u.getSenha())) {
            ra.addFlashAttribute("erro", "E-mail ou senha incorretos.");
            return "redirect:/login";
        }
        session.setAttribute("usuarioId", u.getId());
        return "redirect:/";
    }
    @GetMapping("/cadastro") public String cadastro() { return "cadastro"; }
    @PostMapping("/cadastro")
    public String cadastrar(@RequestParam String nome, @RequestParam String email, @RequestParam String senha, RedirectAttributes ra) {
        String e = email.trim().toLowerCase();
        if (usuarios.existsByEmail(e)) { ra.addFlashAttribute("erro", "Este e-mail já está cadastrado."); return "redirect:/cadastro"; }
        if (senha.length() < 6) { ra.addFlashAttribute("erro", "A senha deve ter pelo menos 6 caracteres."); return "redirect:/cadastro"; }
        Usuario u = new Usuario(); u.setNome(nome.trim()); u.setEmail(e); u.setSenha(encoder.encode(senha)); u.setPerfil("CLIENTE"); usuarios.save(u);
        ra.addFlashAttribute("mensagem", "Cadastro realizado. Agora entre com seu e-mail e senha.");
        return "redirect:/login";
    }
    @GetMapping("/logout") public String sair(HttpSession session) { session.invalidate(); return "redirect:/"; }
}
