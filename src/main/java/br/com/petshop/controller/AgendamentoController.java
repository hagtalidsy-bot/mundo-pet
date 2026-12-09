package br.com.petshop.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import br.com.petshop.model.*;
import br.com.petshop.repository.*;
import br.com.petshop.service.AcessoService;
import jakarta.servlet.http.HttpSession;

@Controller
public class AgendamentoController {
    private final AgendamentoRepository agendamentos; private final PetRepository pets; private final ServicoRepository servicos; private final UsuarioRepository usuarios; private final AcessoService acesso;
    public AgendamentoController(AgendamentoRepository a,PetRepository p,ServicoRepository s,UsuarioRepository u,AcessoService ac){agendamentos=a;pets=p;servicos=s;usuarios=u;acesso=ac;}
    @GetMapping("/agendamentos") public String cliente(HttpSession s,Model m){String b=acesso.exigirPerfil(s,"CLIENTE");if(b!=null)return b;Usuario u=acesso.usuarioLogado(s);m.addAttribute("pets",pets.findByCliente_Id(u.getId()));m.addAttribute("servicos",servicos.findAll());m.addAttribute("agendamentos",agendamentos.findByCliente_IdOrderByDataAscHorarioAsc(u.getId()));return "agendamentos";}
    @PostMapping("/agendamentos/salvar") public String solicitar(@RequestParam Long petId,@RequestParam Long servicoId,@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate data,@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.TIME) LocalTime horario,HttpSession s,RedirectAttributes ra){String b=acesso.exigirPerfil(s,"CLIENTE");if(b!=null)return b;Usuario u=acesso.usuarioLogado(s);Pet p=pets.findByIdAndCliente_Id(petId,u.getId()).orElse(null);Servico sv=servicos.findById(servicoId).orElse(null);if(p==null||sv==null||data.isBefore(LocalDate.now())){ra.addFlashAttribute("erro","Confira o pet, o serviço e a data escolhidos.");return "redirect:/agendamentos";}Agendamento a=new Agendamento();a.setCliente(u);a.setPet(p);a.setServico(sv);a.setData(data);a.setHorario(horario);a.setStatus("PENDENTE");agendamentos.save(a);ra.addFlashAttribute("mensagem","Solicitação enviada. Aguarde a confirmação.");return "redirect:/agendamentos";}
    @GetMapping("/admin/agendamentos") public String admin(HttpSession s,Model m){String b=acesso.exigirPerfil(s,"ADMIN");if(b!=null)return b;m.addAttribute("agendamentos",agendamentos.findAll());return "admin-agendamentos";}
    @PostMapping("/admin/agendamentos/editar") public String editar(@RequestParam Long id,@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate data,@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.TIME) LocalTime horario,@RequestParam String status,HttpSession s,RedirectAttributes ra){String b=acesso.exigirPerfil(s,"ADMIN");if(b!=null)return b;Agendamento a=agendamentos.findById(id).orElse(null);if(a!=null){a.setData(data);a.setHorario(horario);a.setStatus(status);agendamentos.save(a);ra.addFlashAttribute("mensagem","Agendamento atualizado.");}return "redirect:/admin/agendamentos";}
    @GetMapping("/funcionario/agendamentos") public String funcionario(HttpSession s,Model m){String b=acesso.exigirPerfil(s,"FUNCIONARIO");if(b!=null)return b;m.addAttribute("agendamentos",agendamentos.findAll());return "funcionario-agendamentos";}
}
