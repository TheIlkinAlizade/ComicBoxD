package com.letterpile.comicboxd.service;

import com.letterpile.comicboxd.dto.BrandDto;
import com.letterpile.comicboxd.entities.Brand;
import com.letterpile.comicboxd.repositories.BrandRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@Transactional
public class BrandService {
    private final BrandRepository repo;
    public BrandService(BrandRepository repo) { this.repo = repo; }

    public List<BrandDto> getAll() {
        return repo.findAll().stream().map(b -> new BrandDto(b.getId(), b.getName(), b.getDescription())).collect(Collectors.toList());
    }

    public BrandDto getById(Long id) {
        Brand b = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Brand not found"));
        return new BrandDto(b.getId(), b.getName(), b.getDescription());
    }

    public BrandDto create(BrandDto dto) {
        Brand b = new Brand();
        b.setName(dto.getName());
        b.setDescription(dto.getDescription());
        Brand saved = repo.save(b);
        return new BrandDto(saved.getId(), saved.getName(), saved.getDescription());
    }

    public BrandDto update(Long id, BrandDto dto) {
        Brand b = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Brand not found"));
        b.setName(dto.getName());
        b.setDescription(dto.getDescription());
        Brand saved = repo.save(b);
        return new BrandDto(saved.getId(), saved.getName(), saved.getDescription());
    }

    public void delete(Long id) { repo.deleteById(id); }
}
