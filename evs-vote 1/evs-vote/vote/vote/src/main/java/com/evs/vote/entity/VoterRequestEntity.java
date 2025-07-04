
package com.evs.vote.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import com.evs.vote.enums.VoterStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "voter_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class VoterRequestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long requestId;

    private Long userId;
    private String aadhaarNumber;
    private String state;
    private String district;
    private String constituency;

    @Enumerated(EnumType.STRING)
    private VoterStatus status;
    
    private String voterId;
    
    private LocalDate requestDate;
    
    @PrePersist
    public void setTime()
    {
    	requestDate=LocalDate.now();
    }

}


