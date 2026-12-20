package com.example.TrailProject.Controller;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(
    @NotBlank @Size(max = 255) String name,
    @NotNull @Min(0) Integer quantity,
    @NotNull @DecimalMin("0.00") @Digits(integer = 12, fraction = 2) BigDecimal price
) {}
