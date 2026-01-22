package kaspi.lab.delivery.dto.response;


import kaspi.lab.delivery.entity.DeliveryStatus;

import java.time.Instant;
import java.util.UUID;

public record DeliveryResponse(Long id, Long productId, String address, DeliveryStatus status, Instant createdOn,
                               UUID eventId) {
}