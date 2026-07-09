package demo.prototype.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DetailsDto {
    @NotBlank
    String title;

    String description;

    @NotNull
    LocalDate download_date;

    @NotNull
    Boolean status;
}