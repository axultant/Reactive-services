package kaspi.lab.delivery.mapper;

import kaspi.lab.delivery.dto.request.DeliveryCreateRequest;
import kaspi.lab.delivery.dto.response.DeliveryResponse;

import kaspi.lab.delivery.entity.Delivery;
import org.mapstruct.Mapper;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Mapper(componentModel = "spring")
public interface DeliveryMapper {

    DeliveryResponse toResponse(Delivery delivery);

    // OffsetDateTime -> Instant
    default Instant map(OffsetDateTime value) {
        return value == null ? null : value.toInstant();
    }

    // (если нужно и обратно)
    default OffsetDateTime map(Instant value) {
        return value == null ? null : OffsetDateTime.ofInstant(value, ZoneOffset.UTC);
    }
}
