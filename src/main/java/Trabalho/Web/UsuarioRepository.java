package Trabalho.Web;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

/** Repositório JPA para consulta e persistência de usuários. */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

	Optional<Usuario> findByEmailIgnoreCase(String email);

	boolean existsByEmailIgnoreCase(String email);
}
