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
@Table(name="user_type")
@Data
@ToString
public class UserType {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long typeID;

    @Column(unique = true,length = 32)
    private String typeName;



}
