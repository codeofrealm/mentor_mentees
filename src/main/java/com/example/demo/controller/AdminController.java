package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.model.MentorMenteeMap;
import com.example.demo.service.AdminService;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ---------------------------------------------------
    // 1. Create Mentor
    // ---------------------------------------------------
    @PostMapping("/mentor")
    public Map<String, Object> createMentor(@RequestBody User mentor) {
        User saved = adminService.createMentor(mentor);

        Map<String, Object> response = new HashMap<>();
        response.put("id", saved.getId());
        response.put("message", "Mentor created successfully");

        return response;
    }

    // ---------------------------------------------------
    // 2. Create Mentee
    // ---------------------------------------------------
    @PostMapping("/mentee")
    public Map<String, Object> createMentee(@RequestBody User mentee) {
        User saved = adminService.createMentee(mentee);

        Map<String, Object> response = new HashMap<>();
        response.put("id", saved.getId());
        response.put("message", "Mentee created successfully");

        return response;
    }

    // ---------------------------------------------------
    // 3. Get all mentors
    // ---------------------------------------------------
    @GetMapping("/mentors")
    public List<Map<String, Object>> getAllMentors() {
        List<User> mentors = adminService.getMentors();

        List<Map<String, Object>> response = new ArrayList<>();

        for (User mentor : mentors) {
            Map<String, Object> data = new HashMap<>();
            data.put("id", mentor.getId());
            data.put("name", mentor.getName());
            data.put("email", mentor.getEmail());
            response.add(data);
        }

        return response;
    }

    // ---------------------------------------------------
    // 4. Get all mentees
    // ---------------------------------------------------
    @GetMapping("/mentees")
    public List<Map<String, Object>> getAllMentees() {
        List<User> mentees = adminService.getMentees();

        List<Map<String, Object>> response = new ArrayList<>();

        for (User mentee : mentees) {
            Map<String, Object> data = new HashMap<>();
            data.put("id", mentee.getId());
            data.put("name", mentee.getName());
            data.put("email", mentee.getEmail());
            response.add(data);
        }

        return response;
    }

    // ---------------------------------------------------
    // 5. Assign mentee to mentor
    // ---------------------------------------------------
    @PostMapping("/assign")
    public Map<String, Object> assignMentee(@RequestBody Map<String, UUID> body) {

        UUID mentorId = body.get("mentorId");
        UUID menteeId = body.get("menteeId");

        MentorMenteeMap saved = adminService.assignMentee(mentorId, menteeId);

        Map<String, Object> response = new HashMap<>();
        response.put("id", saved.getId());
        response.put("message", "Mentee assigned to mentor");

        return response;
    }

    // ---------------------------------------------------
    // 6. View mentor → mentees
    // ---------------------------------------------------
    @GetMapping("/mentor/{mentorId}/mentees")
    public List<Map<String, Object>> getMenteesByMentor(@PathVariable UUID mentorId) {

        List<MentorMenteeMap> mappings = adminService.getMenteesByMentor(mentorId);

        List<Map<String, Object>> response = new ArrayList<>();

        for (MentorMenteeMap map : mappings) {
            Map<String, Object> data = new HashMap<>();
            data.put("menteeId", map.getMentee().getId());
            data.put("menteeName", map.getMentee().getName());
            response.add(data);
        }

        return response;
    }
}
