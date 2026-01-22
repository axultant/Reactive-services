package kaspi.lab.delivery.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record DeliveryCreateRequest(@NotNull(message = "Product ID is required")
                                    @Positive(message = "Product ID must be positive") Long productId,
                                    @NotBlank(message = "Address is required")
                                    @Size(max = 500, message = "Address must be at most 500 characters") String address
                                    ) {

}
