package setup.demo.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingRequestDTO {
    @NotNull
    private UUID loadId;

    @NotBlank
    private String transporterId;

    @Min(0)
    private double proposedRate;

    private String comment;

    @NotNull
    private LocalDateTime requestedAt;
}
