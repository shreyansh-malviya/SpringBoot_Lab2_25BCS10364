package edu.sst.volunteershifthub.service;

import edu.sst.volunteershifthub.dto.*;
import edu.sst.volunteershifthub.entity.OrganizerProfile;
import edu.sst.volunteershifthub.exception.DuplicateEmailException;
import edu.sst.volunteershifthub.exception.NotFoundException;
import edu.sst.volunteershifthub.repository.OrganizerProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrganizerProfileService {

    private final OrganizerProfileRepository repository;

    public OrganizerProfileService(OrganizerProfileRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public OrganizerProfileResponse create(OrganizerProfileCreateRequest request) {
        requireEmailFree(request.contactEmail(), null);
        OrganizerProfile entity = new OrganizerProfile();
        entity.setOrganizationName(request.organizationName());
        entity.setContactEmail(request.contactEmail());
        entity.setMission(request.mission());
        entity.setCauses(request.causes() == null ? new ArrayList<>() : new ArrayList<>(request.causes()));
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<OrganizerProfileResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public OrganizerProfileResponse findById(Long id) {
        return toResponse(require(id));
    }

    /** PUT: the request carries the full editable state, so every field is overwritten. */
    @Transactional
    public OrganizerProfileResponse replace(Long id, OrganizerProfileReplaceRequest request) {
        OrganizerProfile entity = require(id);
        requireEmailFree(request.contactEmail(), id);
        entity.setOrganizationName(request.organizationName());
        entity.setContactEmail(request.contactEmail());
        entity.setMission(request.mission());
        entity.setCauses(request.causes() == null ? new ArrayList<>() : new ArrayList<>(request.causes()));
        return toResponse(repository.save(entity));   // the generated id is preserved
    }

    /** PATCH: only non-null fields are applied; everything else keeps its current value. */
    @Transactional
    public OrganizerProfileResponse patch(Long id, OrganizerProfilePatchRequest request) {
        OrganizerProfile entity = require(id);
        if (request.organizationName() != null) entity.setOrganizationName(request.organizationName());
        if (request.contactEmail() != null) {
            requireEmailFree(request.contactEmail(), id);
            entity.setContactEmail(request.contactEmail());
        }
        if (request.mission() != null) entity.setMission(request.mission());
        if (request.causes() != null) entity.setCauses(new ArrayList<>(request.causes()));
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<OrganizerProfileResponse> searchByTag(String tag) {
        return repository.findDistinctByTag(tag).stream().map(this::toResponse).toList();
    }

    private OrganizerProfile require(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("No organizer profile with id " + id));
    }

    /** A contact email may not collide with another profile's. */
    private void requireEmailFree(String email, Long allowedId) {
        repository.findByEmailIgnoreCase(email).ifPresent(found -> {
            if (allowedId == null || !found.getId().equals(allowedId)) {
                throw new DuplicateEmailException("Contact email already in use: " + email);
            }
        });
    }

    private OrganizerProfileResponse toResponse(OrganizerProfile e) {
        return new OrganizerProfileResponse(e.getId(), e.getOrganizationName(), e.getContactEmail(),
                e.getMission(), List.copyOf(e.getCauses()));
    }
}
