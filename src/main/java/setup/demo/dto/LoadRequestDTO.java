package setup.demo.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoadRequestDTO {
    @NotBlank
    private String shipperId;

    @NotNull
    private FacilityDTO facility;

    @NotBlank
    private String productType;

    @NotBlank
    private String truckType;

    @Min(1)
    private int noOfTrucks;

    @Min(0)
    private double weight;

    private String comment;

    @NotNull
    private LocalDateTime datePosted;
}
