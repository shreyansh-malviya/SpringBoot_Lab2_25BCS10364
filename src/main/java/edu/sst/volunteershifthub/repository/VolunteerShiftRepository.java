package edu.sst.volunteershifthub.repository;

import edu.sst.volunteershifthub.entity.VolunteerShift;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VolunteerShiftRepository extends JpaRepository<VolunteerShift, Long> {

    @Query("select distinct s from VolunteerShift s join s.tags t where lower(t) = lower(:tag)")
    List<VolunteerShift> findDistinctByTag(@Param("tag") String tag);

    /** Derived from the owner association; the service checks the profile exists first. */
    List<VolunteerShift> findByOwner_Id(Long ownerId);
}
