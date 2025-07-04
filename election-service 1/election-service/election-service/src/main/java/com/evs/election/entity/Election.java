package com.evs.election.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
    name = "election",
    uniqueConstraints = @UniqueConstraint(columnNames = "name")
)
public class Election {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "election_seq")
    @SequenceGenerator(name = "election_seq", sequenceName = "election_sequence", initialValue = 1001, allocationSize = 1)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @NotBlank
    private String state;

    @NotBlank
    private String constituency;

    @Future(message = "Scheduled date must be in the future")
    private LocalDate scheduledDate;

    private LocalDate declaredDate;

    @OneToMany(mappedBy = "election", cascade = CascadeType.ALL)
    private List<Candidate> candidates;

    @PrePersist
    public void prePersist() {
        this.declaredDate = LocalDate.now();
    }
}
