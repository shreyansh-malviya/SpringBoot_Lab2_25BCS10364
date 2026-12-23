package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

/** ownerId must refer to an existing profile, otherwise 404. */
public record VolunteerShiftCreateRequest(
        @NotBlank String title,
        String description,
        List<String> tags,
        @NotNull Long ownerId) {}
