package com.example.Session13_baitap02.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "session13_db")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "unit", nullable = false)
    private String unit;


}