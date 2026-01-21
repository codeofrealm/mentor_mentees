package com.example.demo.repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.MentorMenteeMap;
import com.example.demo.model.User;

public interface MentorMenteeMapRepository extends JpaRepository<MentorMenteeMap, UUID> {

    List<MentorMenteeMap> findByMentor(User mentor);

    Optional<MentorMenteeMap> findByMentee(User mentee);
}