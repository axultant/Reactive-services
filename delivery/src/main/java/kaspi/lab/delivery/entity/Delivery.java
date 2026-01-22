package kaspi.lab.delivery.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@Table("delivery_product")
public class Delivery {

    @Id
    private Long id;

    @Column("event_id")
    private UUID eventId;

    @Column("product_id")
    private Long productId;

    @Column("address")
    private String address;

    @Column("status")
    private DeliveryStatus status;

    @Column("created_on")
    private OffsetDateTime createdOn;

    public static Delivery createNew(Long productId, String address) {
        Delivery d = new Delivery();
        d.setEventId(UUID.randomUUID());
        d.setProductId(productId);
        d.setAddress(address);
        d.setStatus(DeliveryStatus.PENDING);
        d.setCreatedOn(OffsetDateTime.now());
        return d;
    }
}
