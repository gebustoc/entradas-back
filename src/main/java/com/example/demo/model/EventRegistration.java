package com.example.demo.model;


import org.antlr.v4.runtime.misc.NotNull;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
@Table(name="event_registration")
public class EventRegistration {


    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long registrationID;

    @ManyToOne
    @JoinColumn(name = "userID", nullable = false)
    private User postedBy;
    
    @ManyToOne
    @JoinColumn(name = "eventID", nullable = false)
    private Event eventFor;

    @Column(nullable = false)
    private String verifierCode;

    
}
