package edu.sst.volunteershifthub.dto;

import jakarta.validation.constraints.Email;
import java.util.List;

/**
 * PATCH changes only what is supplied. Every field is nullable and a null means
 * "leave unchanged" -- this API does not use PATCH to blank a field, so an
 * explicit null is indistinguishable from an omitted one and both are ignored.
 */
public record OrganizerProfilePatchRequest(
        String organizationName,
        @Email String contactEmail,
        String mission,
        List<String> causes) {}
