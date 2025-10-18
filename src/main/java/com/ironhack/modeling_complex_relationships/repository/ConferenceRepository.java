package com.ironhack.modeling_complex_relationships.repository;

import com.ironhack.modeling_complex_relationships.model.Conference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConferenceRepository extends JpaRepository<Conference, Integer> { }
