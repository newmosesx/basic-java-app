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
    private String title;

    private String description;

    @NotNull
    private LocalDate download_date;

    @NotNull
    private Boolean status;
}