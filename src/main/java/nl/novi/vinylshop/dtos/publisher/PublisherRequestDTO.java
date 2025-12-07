package nl.novi.vinylshop.dtos.publisher;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;

public class PublisherRequestDTO {

    @NotNull(message = "Name cannot be empty")
    @Max(value = 50, message = "Name cannot be longer than 50 characters")
    private String name;
}
