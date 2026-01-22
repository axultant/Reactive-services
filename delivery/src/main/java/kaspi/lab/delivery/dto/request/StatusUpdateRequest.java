package kaspi.lab.delivery.dto.request;

import jakarta.validation.constraints.NotNull;
import kaspi.lab.delivery.entity.DeliveryStatus;

public record StatusUpdateRequest(
        @NotNull(message = "Status is required")
        DeliveryStatus status
) {}