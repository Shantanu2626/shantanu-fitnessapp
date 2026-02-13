package com.shantanu.fitnessapp.repository;

import com.shantanu.fitnessapp.model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityRepo extends JpaRepository<Activity , Long> {
}
