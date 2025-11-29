package com.letterpile.comicboxd.service;

import com.letterpile.comicboxd.dto.AuthorDto;
import com.letterpile.comicboxd.entities.Author;
import com.letterpile.comicboxd.repositories.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@Transactional
public class AuthorService {
    private final AuthorRepository repo;
    public AuthorService(AuthorRepository repo) { this.repo = repo; }

    public List<AuthorDto> getAll() {
        return repo.findAll().stream().map(a -> new AuthorDto(a.getId(), a.getName(), a.getBio())).collect(Collectors.toList());
    }
    public AuthorDto getById(Long id) {
        Author a = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Author not found"));
        return new AuthorDto(a.getId(), a.getName(), a.getBio());
    }
    public AuthorDto create(AuthorDto dto) {
        Author a = new Author();
        a.setName(dto.getName());
        a.setBio(dto.getBio());
        Author saved = repo.save(a);
        return new AuthorDto(saved.getId(), saved.getName(), saved.getBio());
    }
    public AuthorDto update(Long id, AuthorDto dto) {
        Author a = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Author not found"));
        a.setName(dto.getName());
        a.setBio(dto.getBio());
        Author saved = repo.save(a);
        return new AuthorDto(saved.getId(), saved.getName(), saved.getBio());
    }
    public void delete(Long id) { repo.deleteById(id); }
}
