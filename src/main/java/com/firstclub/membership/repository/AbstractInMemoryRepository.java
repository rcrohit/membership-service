package com.firstclub.membership.repository;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public abstract class AbstractInMemoryRepository<T> implements BaseRepository<T> {

    protected final ConcurrentHashMap<Long, T> storage = new ConcurrentHashMap<>();

    private final AtomicLong sequence = new AtomicLong(1);

    @Override
    public T save(T entity) {

        try {

            Method getId = entity.getClass().getMethod("getId");

            Long id = (Long) getId.invoke(entity);

            if (id == null) {

                id = sequence.getAndIncrement();

                Method setId =
                        entity.getClass().getMethod("setId", Long.class);

                setId.invoke(entity, id);

            }

            storage.put(id, entity);

            return entity;

        } catch (Exception ex) {

            throw new RuntimeException(ex);

        }

    }

    @Override
    public Optional<T> findById(Long id) {

        return Optional.ofNullable(storage.get(id));

    }

    @Override
    public List<T> findAll() {

        return new ArrayList<>(storage.values());

    }

    @Override
    public void delete(Long id) {

        storage.remove(id);

    }

    @Override
    public boolean exists(Long id) {

        return storage.containsKey(id);

    }

}
