package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

/** Full state required to create a profile. Missing/blank required fields are a 400. */
public record OrganizerProfileCreateRequest(
        @NotBlank String organizationName,
        @NotBlank @Email String contactEmail,
        String mission,
        List<String> causes) {}
