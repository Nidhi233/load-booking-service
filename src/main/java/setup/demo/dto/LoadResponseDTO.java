package setup.demo.dto;

import setup.demo.entity.LoadStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoadResponseDTO {
    private UUID id;
    private String shipperId;
    private FacilityDTO facility;
    private String productType;
    private String truckType;
    private int noOfTrucks;
    private double weight;
    private String comment;
    private LocalDateTime datePosted;
    private LoadStatus status;
}
