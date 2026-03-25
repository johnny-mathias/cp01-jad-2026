package br.com.fiap.sistemaLoja.services;

import br.com.fiap.sistemaLoja.models.User;
import br.com.fiap.sistemaLoja.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository repository;

    public List<User> getAll() {
        return repository.findAll();
    }

    public User addUser(User user) {
        return repository.save(user);
    }

    public Optional<User> getUserById(Integer id) {
        return repository.findById(id);
    }

    public void deleteUser(Integer id) {
        var optionalUser = getUserById(id);
        if (optionalUser.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado");
        }
        repository.deleteById(id);
    }

    public User updateUser(Integer id, User newUser) {
        var optionalUser = getUserById(id);
        if (optionalUser.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado");
        }
        newUser.setId(id);
        return repository.save(newUser);
    }
}