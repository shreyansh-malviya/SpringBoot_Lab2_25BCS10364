package edu.sst.volunteershifthub.dto;

import java.util.List;

/** Same null-means-unchanged rule as the profile patch. */
public record VolunteerShiftPatchRequest(
        String title,
        String description,
        List<String> tags,
        Long ownerId) {}
