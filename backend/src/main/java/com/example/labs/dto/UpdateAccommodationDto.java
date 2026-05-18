package com.example.labs.dto;

import com.example.labs.model.Category;
import com.example.labs.model.Condition;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateAccommodationDto {
    @NotBlank(message = "Name is mandatory")
    private String name;

    @NotNull
    private Category category;

    @NotNull
    private Condition condition;

    @Min(1)
    private Integer numRooms;

    @NotNull
    private Long hostId;
}
