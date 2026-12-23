package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

/** PUT supplies the complete editable state; every editable field is required. */
public record OrganizerProfileReplaceRequest(
        @NotBlank String organizationName,
        @NotBlank @Email String contactEmail,
        String mission,
        List<String> causes) {}
