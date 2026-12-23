package edu.sst.volunteershifthub.dto;

import java.util.List;

/** What reads and writes return; entities never leave the service layer. */
public record OrganizerProfileResponse(
        Long id,
        String organizationName,
        String contactEmail,
        String mission,
        List<String> causes) {}
