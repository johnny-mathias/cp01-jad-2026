package br.com.fiap.sistemaLoja.repositories;

import br.com.fiap.sistemaLoja.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
