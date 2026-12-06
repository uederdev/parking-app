package br.com.techagro.parking.domain.repository;

import br.com.techagro.parking.domain.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {

    @Query("select u from Usuario u where lower(u.username) = lower(:username)")
    Optional<Usuario> findByUsername(String username);
}
