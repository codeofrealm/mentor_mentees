package com.example.demo.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.model.MentorMenteeMap;
import com.example.demo.model.User;
import com.example.demo.repository.MentorMenteeMapRepository;
import com.example.demo.repository.UserRepository;


@Service
public class AdminService {

    private final UserRepository userRepository;
    private final MentorMenteeMapRepository mapRepository;

    public AdminService(UserRepository userRepository, MentorMenteeMapRepository mapRepository) {
        this.userRepository = userRepository;
        this.mapRepository = mapRepository;
    }

    // 1. Create Mentor
    public User createMentor(User mentor) {
        mentor.setRole("MENTOR");
        return userRepository.save(mentor);
    }

    // 2. Create Mentee
    public User createMentee(User mentee) {
        mentee.setRole("MENTEE");
        return userRepository.save(mentee);
    }

    // 3. Get all mentors
    public List<User> getMentors() {
        return userRepository.findByRole("MENTOR");
    }

    // 4. Get all mentees
    public List<User> getMentees() {
        return userRepository.findByRole("MENTEE");
    }

    // 5. Assign mentee to mentor
    public MentorMenteeMap assignMentee(UUID mentorId, UUID menteeId) {
        User mentor = userRepository.findById(mentorId).orElseThrow();
        User mentee = userRepository.findById(menteeId).orElseThrow();

        MentorMenteeMap map = new MentorMenteeMap();
        map.setMentor(mentor);
        map.setMentee(mentee);

        return mapRepository.save(map);
    }

    // 6. View mentor → mentees
    public List<MentorMenteeMap> getMenteesByMentor(UUID mentorId) {
        User mentor = userRepository.findById(mentorId).orElseThrow();
        return mapRepository.findByMentor(mentor);
    }
}
