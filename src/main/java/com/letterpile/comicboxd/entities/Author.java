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
@Table(name = "authors")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    @Column(length = 2000)
    private String bio;

    // inverse side of many-to-many - optional
    @ManyToMany(mappedBy = "authors", fetch = FetchType.LAZY)
    private Set<Comic> comics = new HashSet<>();
}
