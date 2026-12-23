package edu.sst.volunteershifthub.repository;

import edu.sst.volunteershifthub.entity.OrganizerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface OrganizerProfileRepository extends JpaRepository<OrganizerProfile, Long> {

    /**
     * Duplicate-email check for 409. The field is named contactEmail, so the
     * derived form would look for a property called "email" and fail at startup.
     * The brief requires this method name, so the query is written explicitly.
     */
    @Query("select p from OrganizerProfile p where lower(p.contactEmail) = lower(:email)")
    Optional<OrganizerProfile> findByEmailIgnoreCase(@Param("email") String email);

    /**
     * Explicit JPQL with a bound parameter: the tag lives in an element collection,
     * so the derived-name form cannot express it. DISTINCT keeps a profile from
     * repeating when the join matches more than one cause.
     */
    @Query("select distinct p from OrganizerProfile p join p.causes c where lower(c) = lower(:tag)")
    List<OrganizerProfile> findDistinctByTag(@Param("tag") String tag);
}
