package br.com.terraria.service;

import br.com.terraria.model.Identifiable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

public class CrudService<T extends Identifiable> {

    private final JpaRepository<T, Long> repository;

    public CrudService(JpaRepository<T, Long> repository) {
        this.repository = repository;
    }

    public List<T> findAll() {
        return repository.findAll();
    }

    public T findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro nao encontrado."));
    }

    public T create(T entity) {
        entity.setId(null);
        return repository.save(entity);
    }

    public T update(Long id, T entity) {
        findById(id);
        entity.setId(id);
        return repository.save(entity);
    }

    public void delete(Long id) {
        T entity = findById(id);
        repository.delete(entity);
    }
}
