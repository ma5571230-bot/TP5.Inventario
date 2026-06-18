package com.inventory.smart.repository;

import java.util.List;
import java.util.Optional;

public interface IGenericRepository<T, ID> {
    List<T> findAll();
    Optional<T> findById(ID id);
    T save(T entity);
    void deleteById(ID id);
    boolean existsById(ID id);
    long count();
}
