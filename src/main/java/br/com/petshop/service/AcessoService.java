package br.com.petshop.service;

import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import br.com.petshop.model.Usuario;
import br.com.petshop.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;

@Service
public class AcessoService {
    private final UsuarioRepository usuarios;
    public AcessoService(UsuarioRepository usuarios) { this.usuarios = usuarios; }
    public Usuario usuarioLogado(HttpSession session) {
        Object id = session.getAttribute("usuarioId");
        if (!(id instanceof Long)) return null;
        return usuarios.findById((Long) id).orElse(null);
    }
    public String exigirPerfil(HttpSession session, String perfil) {
        Usuario u = usuarioLogado(session);
        if (u == null) return "redirect:/login";
        if (!perfil.equals(u.getPerfil())) return "redirect:/";
        return null;
    }
}
