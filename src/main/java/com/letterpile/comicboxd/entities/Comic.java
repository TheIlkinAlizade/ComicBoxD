package com.letterpile.comicboxd.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "comics")
public class Comic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 2000)
    private String description;

    private String authorNote; // optional extra

    // many comics -> one brand
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    // many-to-many with authors
    @JoinTable(
            name = "comic_authors",
            joinColumns = @JoinColumn(name = "comic_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    @ManyToMany(fetch = FetchType.LAZY)
    private Set<Author> authors = new HashSet<>();

    // basic rating fields (aggregate). Replace with Ratings entity later.
    private Double averageRating = 0.0;
    private Integer ratingCount = 0;

    // optional cover filename saved by your FileService
    private String coverFilename;
}
