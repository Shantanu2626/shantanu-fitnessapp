package com.shantanu.fitnessapp.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Enumerated(EnumType.STRING)
    private ActivityType type;

    private Integer duration;
    private Integer caloriesBurn;
    private LocalDateTime startTime;

    @ManyToOne()
    @JoinColumn(name = "user_id")
    private User user;
}
