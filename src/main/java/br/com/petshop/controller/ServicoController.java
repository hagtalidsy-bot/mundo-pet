package br.com.petshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import br.com.petshop.model.Servico;
import br.com.petshop.repository.ServicoRepository;
import br.com.petshop.service.AcessoService;
import jakarta.servlet.http.HttpSession;

@Controller
public class ServicoController {
    private final ServicoRepository servicos; private final AcessoService acesso;
    public ServicoController(ServicoRepository servicos,AcessoService acesso){this.servicos=servicos;this.acesso=acesso;}
    @GetMapping("/admin/servicos") public String listar(HttpSession s,Model m){String b=acesso.exigirPerfil(s,"ADMIN");if(b!=null)return b;m.addAttribute("servicos",servicos.findAll());return "admin-servicos";}
    @PostMapping("/admin/servicos/salvar") public String salvar(@RequestParam(required=false) Long id,@RequestParam String nome,@RequestParam String descricao,@RequestParam Double preco,HttpSession s,RedirectAttributes ra){String b=acesso.exigirPerfil(s,"ADMIN");if(b!=null)return b;Servico x=id==null?new Servico():servicos.findById(id).orElse(new Servico());x.setNome(nome);x.setDescricao(descricao);x.setPreco(preco);servicos.save(x);ra.addFlashAttribute("mensagem","Serviço salvo com sucesso.");return "redirect:/admin/servicos";}
    @PostMapping("/admin/servicos/excluir") public String excluir(@RequestParam Long id,HttpSession s,RedirectAttributes ra){String b=acesso.exigirPerfil(s,"ADMIN");if(b!=null)return b;try{servicos.deleteById(id);ra.addFlashAttribute("mensagem","Serviço excluído.");}catch(Exception e){ra.addFlashAttribute("erro","Não é possível excluir um serviço que já possui agendamentos.");}return "redirect:/admin/servicos";}
}
