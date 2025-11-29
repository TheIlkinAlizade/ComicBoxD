package com.letterpile.comicboxd.service;

import com.letterpile.comicboxd.dto.ComicDto;
import com.letterpile.comicboxd.entities.Author;
import com.letterpile.comicboxd.entities.Brand;
import com.letterpile.comicboxd.entities.Comic;
import com.letterpile.comicboxd.repositories.AuthorRepository;
import com.letterpile.comicboxd.repositories.BrandRepository;
import com.letterpile.comicboxd.repositories.ComicRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class ComicService {

    private final ComicRepository comicRepo;
    private final AuthorRepository authorRepo;
    private final BrandRepository brandRepo;

    public ComicService(ComicRepository comicRepo, AuthorRepository authorRepo, BrandRepository brandRepo) {
        this.comicRepo = comicRepo;
        this.authorRepo = authorRepo;
        this.brandRepo = brandRepo;
    }

    public List<ComicDto> getAll() {
        return comicRepo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public Optional<ComicDto> getById(Long id) {
        return comicRepo.findById(id).map(this::toDto);
    }

    public ComicDto create(ComicDto dto) {
        Comic comic = new Comic();
        comic.setName(dto.getName());
        comic.setDescription(dto.getDescription());
        comic.setCoverFilename(dto.getCoverFilename());
        if (dto.getBrandId() != null) {
            Brand brand = brandRepo.findById(dto.getBrandId()).orElseThrow(() -> new NoSuchElementException("Brand not found"));
            comic.setBrand(brand);
        }
        if (dto.getAuthorIds() != null) {
            Set<Author> authors = dto.getAuthorIds().stream()
                    .map(id -> authorRepo.findById(id).orElseThrow(() -> new NoSuchElementException("Author not found: " + id)))
                    .collect(Collectors.toSet());
            comic.setAuthors(authors);
        }
        comic.setAverageRating(dto.getAverageRating() == null ? 0.0 : dto.getAverageRating());
        comic.setRatingCount(dto.getRatingCount() == null ? 0 : dto.getRatingCount());
        Comic saved = comicRepo.save(comic);
        return toDto(saved);
    }

    public ComicDto update(Long id, ComicDto dto) {
        Comic comic = comicRepo.findById(id).orElseThrow(() -> new NoSuchElementException("Comic not found"));
        comic.setName(dto.getName());
        comic.setDescription(dto.getDescription());
        comic.setCoverFilename(dto.getCoverFilename());
        if (dto.getBrandId() != null) {
            Brand brand = brandRepo.findById(dto.getBrandId()).orElseThrow(() -> new NoSuchElementException("Brand not found"));
            comic.setBrand(brand);
        } else {
            comic.setBrand(null);
        }

        if (dto.getAuthorIds() != null) {
            Set<Author> authors = dto.getAuthorIds().stream()
                    .map(aid -> authorRepo.findById(aid).orElseThrow(() -> new NoSuchElementException("Author not found: " + aid)))
                    .collect(Collectors.toSet());
            comic.setAuthors(authors);
        } else {
            comic.getAuthors().clear();
        }

        // rating fields are updated directly if provided
        if (dto.getAverageRating() != null) comic.setAverageRating(dto.getAverageRating());
        if (dto.getRatingCount() != null) comic.setRatingCount(dto.getRatingCount());

        Comic saved = comicRepo.save(comic);
        return toDto(saved);
    }

    public void deleteById(Long id) {
        comicRepo.deleteById(id);
    }

    private ComicDto toDto(Comic comic) {
        ComicDto dto = new ComicDto();
        dto.setId(comic.getId());
        dto.setName(comic.getName());
        dto.setDescription(comic.getDescription());
        dto.setAverageRating(comic.getAverageRating());
        dto.setRatingCount(comic.getRatingCount());
        dto.setCoverFilename(comic.getCoverFilename());
        if (comic.getBrand() != null) {
            dto.setBrandId(comic.getBrand().getId());
            dto.setBrandName(comic.getBrand().getName());
        }
        dto.setAuthorIds(comic.getAuthors().stream().map(Author::getId).collect(Collectors.toSet()));
        return dto;
    }
}
