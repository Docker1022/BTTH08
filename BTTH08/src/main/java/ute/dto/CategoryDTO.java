package ute.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryDTO {
    private Long id;                 // map từ categoryId
    @NotBlank(message = "Name is required")
    private String name;
}
