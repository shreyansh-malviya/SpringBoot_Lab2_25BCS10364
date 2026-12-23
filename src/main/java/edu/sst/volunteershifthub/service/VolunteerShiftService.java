package edu.sst.volunteershifthub.service;

import edu.sst.volunteershifthub.dto.*;
import edu.sst.volunteershifthub.entity.OrganizerProfile;
import edu.sst.volunteershifthub.entity.VolunteerShift;
import edu.sst.volunteershifthub.exception.NotFoundException;
import edu.sst.volunteershifthub.repository.OrganizerProfileRepository;
import edu.sst.volunteershifthub.repository.VolunteerShiftRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class VolunteerShiftService {

    private final VolunteerShiftRepository repository;
    private final OrganizerProfileRepository profileRepository;

    public VolunteerShiftService(VolunteerShiftRepository repository,
                                 OrganizerProfileRepository profileRepository) {
        this.repository = repository;
        this.profileRepository = profileRepository;
    }

    @Transactional
    public VolunteerShiftResponse create(VolunteerShiftCreateRequest request) {
        VolunteerShift entity = new VolunteerShift();
        entity.setTitle(request.title());
        entity.setDescription(request.description());
        entity.setTags(request.tags() == null ? new ArrayList<>() : new ArrayList<>(request.tags()));
        entity.setOwner(requireOwner(request.ownerId()));
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<VolunteerShiftResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public VolunteerShiftResponse findById(Long id) {
        return toResponse(require(id));
    }

    @Transactional
    public VolunteerShiftResponse replace(Long id, VolunteerShiftReplaceRequest request) {
        VolunteerShift entity = require(id);
        entity.setTitle(request.title());
        entity.setDescription(request.description());
        entity.setTags(request.tags() == null ? new ArrayList<>() : new ArrayList<>(request.tags()));
        entity.setOwner(requireOwner(request.ownerId()));
        return toResponse(repository.save(entity));
    }

    @Transactional
    public VolunteerShiftResponse patch(Long id, VolunteerShiftPatchRequest request) {
        VolunteerShift entity = require(id);
        if (request.title() != null) entity.setTitle(request.title());
        if (request.description() != null) entity.setDescription(request.description());
        if (request.tags() != null) entity.setTags(new ArrayList<>(request.tags()));
        if (request.ownerId() != null) entity.setOwner(requireOwner(request.ownerId()));
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public List<VolunteerShiftResponse> searchByTag(String tag) {
        return repository.findDistinctByTag(tag).stream().map(this::toResponse).toList();
    }

    /** The brief asks for the owner to be checked before its listings are returned. */
    @Transactional(readOnly = true)
    public List<VolunteerShiftResponse> findByOwnerId(Long ownerId) {
        requireOwner(ownerId);
        return repository.findByOwner_Id(ownerId).stream().map(this::toResponse).toList();
    }

    private VolunteerShift require(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("No volunteer shift with id " + id));
    }

    private OrganizerProfile requireOwner(Long ownerId) {
        return profileRepository.findById(ownerId)
                .orElseThrow(() -> new NotFoundException("No organizer profile with id " + ownerId));
    }

    private VolunteerShiftResponse toResponse(VolunteerShift e) {
        return new VolunteerShiftResponse(e.getId(), e.getTitle(), e.getDescription(),
                List.copyOf(e.getTags()), e.getOwner().getId());
    }
}
