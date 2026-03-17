package com.example.demo.model;




import java.sql.Time;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
@Table(name="event")
public class Event {


    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long eventID;

    @Column(length=64,nullable=false)
    private String name;


    @Column(length=512,nullable=false)
    private String locationString;

    @Column(length=512,nullable=false)
    private Time eventStart;

    @ManyToOne
    @JoinColumn(name = "stateID", nullable = false)
    private EventState eventFor;


}
