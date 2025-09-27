package ute.service;

import ute.entity.CategoryEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ICategoryService {
    <S extends CategoryEntity> S save(S entity);
    List<CategoryEntity> findAll();
    Page<CategoryEntity> findAll(Pageable pageable);
    Optional<CategoryEntity> findById(Long id);
    void deleteById(Long id);
    List<CategoryEntity> findByNameContaining(String name);
    Page<CategoryEntity> findByNameContaining(String name, Pageable pageable);
    long count();
}