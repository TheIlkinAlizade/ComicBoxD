package com.letterpile.comicboxd.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BrandDto {
    private Long id;
    private String name;
    private String description;
}
