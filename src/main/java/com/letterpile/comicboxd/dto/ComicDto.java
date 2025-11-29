package com.letterpile.comicboxd.dto;

import lombok.*;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComicDto {
    private Long id;
    private String name;
    private String description;
    private Long brandId;
    private String brandName;
    private Set<Long> authorIds;
    private Double averageRating;
    private Integer ratingCount;
    private String coverFilename;
}
