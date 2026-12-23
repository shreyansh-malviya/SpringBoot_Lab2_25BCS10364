package edu.sst.volunteershifthub.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "organizer_profile",
       uniqueConstraints = @UniqueConstraint(name = "uk_organizer_email", columnNames = "contact_email"))
public class OrganizerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String organizationName;

    /** Unique per the brief: a duplicate contact email is a 409. */
    @Column(name = "contact_email", nullable = false)
    private String contactEmail;

    private String mission;

    /** "causes" in the brief; matched case-insensitively by tag search. */
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "organizer_causes", joinColumns = @JoinColumn(name = "profile_id"))
    @Column(name = "cause")
    private List<String> causes = new ArrayList<>();

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VolunteerShift> listings = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOrganizationName() { return organizationName; }
    public void setOrganizationName(String organizationName) { this.organizationName = organizationName; }
    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
    public String getMission() { return mission; }
    public void setMission(String mission) { this.mission = mission; }
    public List<String> getCauses() { return causes; }
    public void setCauses(List<String> causes) { this.causes = causes; }
    public List<VolunteerShift> getListings() { return listings; }
    public void setListings(List<VolunteerShift> listings) { this.listings = listings; }
}
