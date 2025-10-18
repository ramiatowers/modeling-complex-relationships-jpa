package com.ironhack.modeling_complex_relationships.repository;

import com.ironhack.modeling_complex_relationships.model.Speaker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpeakerRepository extends JpaRepository<Speaker, Integer> { }
