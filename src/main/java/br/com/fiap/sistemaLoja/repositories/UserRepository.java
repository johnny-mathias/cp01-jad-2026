package br.com.fiap.sistemaLoja.repositories;

import br.com.fiap.sistemaLoja.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
