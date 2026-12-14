package com.magsl.dscatalog.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.magsl.dscatalog.dto.CategoryDTO;
import com.magsl.dscatalog.entities.Category;
import com.magsl.dscatalog.repositories.CategoryRepository;
import com.magsl.dscatalog.services.exceptions.DatabaseException;
import com.magsl.dscatalog.services.exceptions.ResourceNotFoundException;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }
    
    @Transactional (readOnly = true)
    public List<CategoryDTO> findAll() {
        List<Category> list = repository.findAll();
        List<CategoryDTO> listDto = list.stream()
                                    .map(x -> new CategoryDTO(x))
                                    .collect(Collectors.toList());
        return listDto;
        // List<CategoryDTO> listDto = new ArrayList<>(null);
        // for (Category cat : list) {
        //     listDto.add(new CategoryDTO(cat));
        // }
        // return listDto;
    }

    @Transactional (readOnly = true)
    public CategoryDTO findById(Long id) {
        Category entity = repository.findById(id)
                          .orElseThrow(() -> new ResourceNotFoundException("Entity not found."));
        return new CategoryDTO(entity);
    }

    @Transactional
    public CategoryDTO insert(CategoryDTO dto) {
        Category entity = new Category();
        entity.setName(dto.getName());
        entity = repository.save(entity);
        return new CategoryDTO(entity);
    }

    @Transactional
    public CategoryDTO update(Long id, CategoryDTO dto) {
        try {
            Category entity = repository.getReferenceById(id);
            entity.setName(dto.getName());
            entity = repository.save(entity);
            return new CategoryDTO(entity);
        }
        catch(EntityNotFoundException e) {
            throw new ResourceNotFoundException("Id " + id + "not found");
        }
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Recurso não encontrado");
        }
        try {
                repository.deleteById(id);    		
        }
        catch (DataIntegrityViolationException e) {
            throw new DatabaseException("Falha de integridade referencial");
        }
    }

}
