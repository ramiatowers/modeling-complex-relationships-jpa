package com.ironhack.modeling_complex_relationships.repository;

import com.ironhack.modeling_complex_relationships.model.Guest;
import com.ironhack.modeling_complex_relationships.model.GuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Integer> {
    List<Guest> findByEvent_Id(Integer eventId);
    List<Guest> findByStatus(GuestStatus status);
}
