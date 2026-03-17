package com.example.demo.model;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="event_type")
@Data
@ToString
public class EventState {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long stateID;

    @Column(unique = true,length = 32)
    private String typeName;
}
