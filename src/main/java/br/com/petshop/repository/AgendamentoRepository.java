package br.com.petshop.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.petshop.model.Agendamento;
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    List<Agendamento> findByCliente_IdOrderByDataAscHorarioAsc(Long clienteId);
}
