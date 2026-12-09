package br.com.petshop.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.petshop.model.Servico;
public interface ServicoRepository extends JpaRepository<Servico, Long> {}
