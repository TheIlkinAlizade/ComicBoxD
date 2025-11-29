package com.letterpile.comicboxd.controllers;

import com.letterpile.comicboxd.dto.ComicDto;
import com.letterpile.comicboxd.service.ComicService;
import com.letterpile.comicboxd.service.FileService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/comics")
public class ComicController {

    private final ComicService service;
    private final FileService fileService;

    @Value("${project.panel}")
    private String path;

    public ComicController(ComicService service, FileService fileService) {
        this.service = service;
        this.fileService = fileService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<ComicDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComicDto> getById(@PathVariable Long id) {
        return service.getById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ComicDto> create(@RequestBody ComicDto dto) {
        ComicDto created = service.create(dto);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ComicDto> update(@PathVariable Long id, @RequestBody ComicDto dto) {
        ComicDto updated = service.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/cover")
    public ResponseEntity<ComicDto> uploadCover(@PathVariable Long id, @RequestPart("file") MultipartFile file) throws IOException {
        String filename = fileService.uploadFile(path, file);
        ComicDto dto = service.getById(id).orElseThrow(() -> new NoSuchElementException("Comic not found"));
        dto.setCoverFilename(filename);
        return ResponseEntity.ok(service.update(id, dto));
    }
}
