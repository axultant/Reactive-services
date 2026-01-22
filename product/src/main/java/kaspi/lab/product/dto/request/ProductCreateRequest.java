package kaspi.lab.product.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductCreateRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 255, message = "Address must be at most 255 characters") String name,
        @NotNull(message = "Price is required")
        @Positive(message = "Price should be positive")
        BigDecimal price,
        @NotBlank(message = "Address is required")
        @Size(max = 500, message = "Address must be at most 500 characters")
        String address) {

}
