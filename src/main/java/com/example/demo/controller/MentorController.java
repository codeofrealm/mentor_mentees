package com.example.demo.controller;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.MentorMenteeMap;
import com.example.demo.model.Task;
import com.example.demo.model.TaskAssignment;
import com.example.demo.service.MentorService;

@RestController
@RequestMapping("/mentor")
public class MentorController {

    private final MentorService mentorService;

    public MentorController(MentorService mentorService) {
        this.mentorService = mentorService;
    }

    // ------------------------------------------------------------
    // 7. Mentor: Get My Mentees
    // ------------------------------------------------------------
    @GetMapping("/{mentorId}/mentees")
    public ResponseEntity<List<Map<String, Object>>> getMyMentees(@PathVariable UUID mentorId) {

        List<MentorMenteeMap> mentees = mentorService.getMyMentees(mentorId);

        List<Map<String, Object>> response = mentees.stream().map(m -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", m.getMentee().getId());
            map.put("name", m.getMentee().getName());
            return map;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // ------------------------------------------------------------
    // 8. Mentor: Create Task
    // ------------------------------------------------------------
    @PostMapping("/{mentorId}/task")
    public ResponseEntity<Map<String, Object>> createTask(
            @PathVariable UUID mentorId,
            @RequestBody Task request
    ) {
        Task task = mentorService.createTask(mentorId, request);

        Map<String, Object> response = new HashMap<>();
        response.put("taskId", task.getId());
        response.put("message", "Task created");

        return ResponseEntity.ok(response);
    }

    // ------------------------------------------------------------
    // 9. Mentor: Get My Tasks
    // ------------------------------------------------------------
    @GetMapping("/{mentorId}/tasks")
    public ResponseEntity<List<Map<String, Object>>> getMyTasks(@PathVariable UUID mentorId) {
        List<Task> tasks = mentorService.getMyTasks(mentorId);

        List<Map<String, Object>> response = tasks.stream().map(t -> {
            Map<String, Object> map = new HashMap<>();
            map.put("taskId", t.getId());
            map.put("title", t.getTitle());
            map.put("description", t.getDescription());
            return map;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // ------------------------------------------------------------
    // 10. Mentor: Assign Task to Mentee
    // ------------------------------------------------------------
    @PostMapping("/task/assign")
    public ResponseEntity<Map<String, Object>> assignTask(@RequestBody Map<String, UUID> req) {

        UUID taskId = req.get("taskId");
        UUID menteeId = req.get("menteeId");

        TaskAssignment assign = mentorService.assignTask(taskId, menteeId);

        Map<String, Object> response = new HashMap<>();
        response.put("assignmentId", assign.getId());
        response.put("message", "Task assigned to mentee");

        return ResponseEntity.ok(response);
    }

    // ------------------------------------------------------------
    // 11. Mentor: Get All Assigned Tasks
    // ------------------------------------------------------------
    @GetMapping("/{mentorId}/assigned-tasks")
    public ResponseEntity<List<Map<String, Object>>> getAssignedTasks(@PathVariable UUID mentorId) {

        List<TaskAssignment> list = mentorService.getAssignedTasks(mentorId);

        List<Map<String, Object>> response = list.stream().map(a -> {
            Map<String, Object> map = new HashMap<>();
            map.put("assignmentId", a.getId());
            map.put("taskTitle", a.getTask().getTitle());
            map.put("menteeName", a.getMentee().getName());
            map.put("status", a.getStatus());
            return map;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // ------------------------------------------------------------
    // 12. Mentor: Get Pending Approvals
    // ------------------------------------------------------------
    @GetMapping("/{mentorId}/pending")
    public ResponseEntity<List<Map<String, Object>>> getPending(@PathVariable UUID mentorId) {

        List<TaskAssignment> list = mentorService.getPending(mentorId);

        List<Map<String, Object>> response = list.stream().map(a -> {
            Map<String, Object> map = new HashMap<>();
            map.put("assignmentId", a.getId());
            map.put("taskTitle", a.getTask().getTitle());
            map.put("menteeName", a.getMentee().getName());
            map.put("status", a.getStatus());
            return map;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // ------------------------------------------------------------
    // 13. Mentor: Confirm Task Completion
    // ------------------------------------------------------------
    @PostMapping("/task/confirm")
    public ResponseEntity<Map<String, Object>> confirmTask(@RequestBody Map<String, UUID> req) {

        UUID assignmentId = req.get("assignmentId");

        mentorService.confirmTask(assignmentId);

        return ResponseEntity.ok(
                Map.of("message", "Task confirmed")
        );
    }

    // ------------------------------------------------------------
    // 14. Mentor: Delete Task
    // ------------------------------------------------------------
    @DeleteMapping("/task/{taskId}")
    public ResponseEntity<Map<String, String>> deleteTask(@PathVariable UUID taskId) {

        mentorService.deleteTask(taskId);

        return ResponseEntity.ok(
                Map.of("message", "Task deleted")
        );
    }
}
