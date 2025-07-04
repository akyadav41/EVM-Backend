package com.evs.election.entity;

import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "party")
public class Party {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Party name is required")
    @Column(unique = true)
    private String name;

    @NotBlank(message = "Leader name is required")
    private String leader;

    @NotBlank(message = "Symbol Url is required")
    private String symbolUrl;

    @OneToMany(mappedBy = "party", cascade = CascadeType.ALL)
    private List<Candidate> candidates;
    
    @ElementCollection
    @CollectionTable(name = "party_members", joinColumns = @JoinColumn(name = "party_id"))
    @Column(name = "member_name")
    private List<String> members;
    
}
