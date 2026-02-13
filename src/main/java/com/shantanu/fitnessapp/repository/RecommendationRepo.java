package com.shantanu.fitnessapp.repository;
import com.shantanu.fitnessapp.model.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecommendationRepo extends JpaRepository<Recommendation,Long> {
}
