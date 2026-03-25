package com.example.hotel.service;

import java.util.Collection;

public interface CRUDService<T> {
    T getById(Long id);
    Collection<T> getAll();
    T create(T item);
    T put(T item);
    void deleteById(Long id);
}
