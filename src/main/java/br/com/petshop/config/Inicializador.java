package br.com.petshop.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import br.com.petshop.model.Usuario;
import br.com.petshop.model.Servico;
import br.com.petshop.repository.UsuarioRepository;
import br.com.petshop.repository.ServicoRepository;

@Configuration
public class Inicializador {
    @Bean
    CommandLineRunner criarDadosIniciais(UsuarioRepository usuarios, ServicoRepository servicos) {
        return args -> {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            if (!usuarios.existsByEmail("admin@mundopet.com")) {
                Usuario admin = new Usuario();
                admin.setNome("Administrador");
                admin.setEmail("admin@mundopet.com");
                admin.setSenha(encoder.encode("Admin@123"));
                admin.setPerfil("ADMIN");
                usuarios.save(admin);
            }
            if (!usuarios.existsByEmail("funcionario@mundopet.com")) {
                Usuario func = new Usuario();
                func.setNome("Funcionário");
                func.setEmail("funcionario@mundopet.com");
                func.setSenha(encoder.encode("Func@123"));
                func.setPerfil("FUNCIONARIO");
                usuarios.save(func);
            }
            if (servicos.count() == 0) {
                Servico banho = new Servico(); banho.setNome("Banho"); banho.setDescricao("Banho para cães e gatos"); banho.setPreco(40.0); servicos.save(banho);
                Servico tosa = new Servico(); tosa.setNome("Tosa"); tosa.setDescricao("Tosa higiênica e estética"); tosa.setPreco(55.0); servicos.save(tosa);
                Servico consulta = new Servico(); consulta.setNome("Cuidados básicos"); consulta.setDescricao("Atendimento e cuidados básicos"); consulta.setPreco(30.0); servicos.save(consulta);
            }
        };
    }
}
