package ute.service.impl;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import ute.entity.CategoryEntity;
import ute.repository.CategoryRepository;
import ute.service.ICategoryService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements ICategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public <S extends CategoryEntity> S save(S entity) {
        if (entity.getCategoryId() == null) return categoryRepository.save(entity);

        Optional<CategoryEntity> opt = findById(entity.getCategoryId());
        if (opt.isPresent()) {
            if (StringUtils.isBlank(entity.getName()))
                entity.setName(opt.get().getName());
        }
        return categoryRepository.save(entity);
    }

    @Override public List<CategoryEntity> findAll() { return categoryRepository.findAll(); }
    @Override public Page<CategoryEntity> findAll(Pageable pageable){ return categoryRepository.findAll(pageable); }
    @Override public Optional<CategoryEntity> findById(Long id){ return categoryRepository.findById(id); }
    @Override public void deleteById(Long id){ categoryRepository.deleteById(id); }
    @Override public List<CategoryEntity> findByNameContaining(String name){ return categoryRepository.findByNameContaining(name); }
    @Override public Page<CategoryEntity> findByNameContaining(String name, Pageable pageable){ return categoryRepository.findByNameContaining(name, pageable); }
    @Override public long count(){ return categoryRepository.count(); }
}