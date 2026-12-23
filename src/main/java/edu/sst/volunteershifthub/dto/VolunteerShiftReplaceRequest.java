package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record VolunteerShiftReplaceRequest(
        @NotBlank String title,
        String description,
        List<String> tags,
        @NotNull Long ownerId) {}
