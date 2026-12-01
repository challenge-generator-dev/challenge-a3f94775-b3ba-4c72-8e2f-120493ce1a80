package domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductRequest(
        @NotBlank(message = "El nombre del producto es obligatorio")
        @Size(max = 100, message = "El nombre del producto no puede exceder los 100 caracteres")
        String name,

        @NotNull(message = "El precio del producto es obligatorio")
        @Positive(message = "El precio debe ser un valor positivo")
        Double price,

        @NotNull(message = "El stock del producto es obligatorio")
        @Positive(message = "El stock debe ser un valor positivo o cero")
        Integer stock,

        @NotBlank(message = "La categoría del producto es obligatoria")
        @Size(max = 50, message = "La categoría no puede exceder los 50 caracteres")
        String category
) {
}