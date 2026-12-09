package br.com.petshop.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.petshop.model.Usuario;
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);
    java.util.List<Usuario> findByPerfil(String perfil);
}
