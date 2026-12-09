package br.com.petshop.repository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.petshop.model.Pet;
public interface PetRepository extends JpaRepository<Pet, Long> {
    List<Pet> findByCliente_Id(Long clienteId);
    Optional<Pet> findByIdAndCliente_Id(Long id, Long clienteId);
}
