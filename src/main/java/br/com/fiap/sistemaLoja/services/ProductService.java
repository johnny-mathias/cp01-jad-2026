package br.com.fiap.sistemaLoja.services;

import br.com.fiap.sistemaLoja.models.Product;
import br.com.fiap.sistemaLoja.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepository repository;

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product addProduct(Product produto) {
        return repository.save(produto);
    }

    public Optional<Product> getProductById(Integer id) {
        return repository.findById(id);
    }

    public void deleteProduct(Integer id) {
        var optionalProduct = getProductById(id);
        if (optionalProduct.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado");
        }
        repository.deleteById(id);
    }

    public Product updateProduct(Integer id, Product newProduct) {
        var optionalProduct = getProductById(id);
        if (optionalProduct.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado");
        }
        newProduct.setId(id);
        return repository.save(newProduct);
    }

}
