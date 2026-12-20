package com.example.pos.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateRouteRequestDto {

    @NotBlank
    @Size(max = 30)
    private String routeCode;

    @NotBlank
    @Size(max = 50)
    private String origin;

    @NotBlank
    @Size(max = 50)
    private String destination;

    @NotNull
    @DecimalMin("0.01")
    @Digits(integer = 19, fraction = 2)
    private BigDecimal farePerSeat;

    @NotNull
    private Boolean active;
}