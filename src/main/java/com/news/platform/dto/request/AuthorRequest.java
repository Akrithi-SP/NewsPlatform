package com.news.platform.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthorRequest {
    @NotBlank(message = "Name must not be blank")
    private String name;
    private String image;
    private String description;

}