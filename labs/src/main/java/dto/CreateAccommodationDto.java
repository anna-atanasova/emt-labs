package dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import model.Category;

@Data
public class CreateAccommodationDto {
    @NotBlank(message = "Name is mandatory")
    private String name;

    @NotNull
    private Category category;

    @Min(1)
    private Integer numRooms;

    @NotNull
    private Long hostId;
}
