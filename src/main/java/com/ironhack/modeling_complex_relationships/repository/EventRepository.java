package com.ironhack.modeling_complex_relationships.repository;

import com.ironhack.modeling_complex_relationships.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Integer> { }