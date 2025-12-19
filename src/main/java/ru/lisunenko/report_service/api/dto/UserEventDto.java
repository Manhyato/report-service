package ru.lisunenko.report_service.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEventDto {

    @NotBlank
    private String eventType;

    @NotNull
    private OffsetDateTime eventTime;
}
