package com.inventory.smart.repository;

import com.inventory.smart.exception.ResourceNotFoundException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public abstract class GenericInMemoryRepository<T, ID> implements IGenericRepository<T, ID> {

    protected final ConcurrentHashMap<ID, T> dataStore = new ConcurrentHashMap<>();
    protected final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public List<T> findAll() {
        return new ArrayList<>(dataStore.values());
    }

    @Override
    public Optional<T> findById(ID id) {
        return Optional.ofNullable(dataStore.get(id));
    }

    @SuppressWarnings("unchecked")
    @Override
    public T save(T entity) {
        try {
            Field idField = entity.getClass().getDeclaredField("id");
            idField.setAccessible(true);
            Object idValue = idField.get(entity);

            if (idValue == null) {
                Long newId = idGenerator.incrementAndGet();
                if (idField.getType().equals(Long.class)) {
                    idField.set(entity, newId);
                    idValue = newId;
                }
            }
            
            dataStore.put((ID) idValue, entity);
            return entity;
        } catch (Exception e) {
            throw new RuntimeException("Error al guardar la entidad mediante Reflection", e);
        }
    }

    @Override
    public void deleteById(ID id) {
        if (!dataStore.containsKey(id)) {
            throw new ResourceNotFoundException("No se encontró el recurso con ID: " + id);
        }
        dataStore.remove(id);
    }

    @Override
    public boolean existsById(ID id) {
        return dataStore.containsKey(id);
    }

    @Override
    public long count() {
        return dataStore.size();
    }
}