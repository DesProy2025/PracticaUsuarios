package usuarios.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import usuarios.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
