package com.example.demo.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.MentorMenteeMap;
import com.example.demo.model.Task;
import com.example.demo.model.TaskAssignment;
import com.example.demo.service.MenteeService;

@RestController
@RequestMapping("/mentee")
public class MenteeController {

    private final MenteeService menteeService;

    public MenteeController(MenteeService menteeService) {
        this.menteeService = menteeService;
    }

    // 15. Mentee: Get My Tasks
    @GetMapping("/{menteeId}/tasks")
    public ResponseEntity<?> getMyTasks(@PathVariable UUID menteeId) {
        List<TaskAssignment> list = menteeService.getMyTasks(menteeId);

        return ResponseEntity.ok(
            list.stream()
                .map(a -> Map.of(
                        "assignmentId", a.getId(),
                        "taskTitle", a.getTask().getTitle(),
                        "status", a.getStatus()
                ))
                .toList()
        );
    }

    // 16. Mentee: View Task Details
    @GetMapping("/task/{taskId}")
    public ResponseEntity<?> getTaskDetails(@PathVariable UUID taskId) {
        Task task = menteeService.getTask(taskId);

        return ResponseEntity.ok(
            Map.of(
                "taskId", task.getId(),
                "title", task.getTitle(),
                "description", task.getDescription()
            )
        );
    }

    // 17. Mentee: Mark Task Completed
    @PostMapping("/task/complete")
    public ResponseEntity<?> markTaskCompleted(@RequestBody Map<String, String> req) {
        UUID assignmentId = UUID.fromString(req.get("assignmentId"));
        menteeService.markCompleted(assignmentId);

        return ResponseEntity.ok(Map.of("message", "Task marked as completed"));
    }

    // 18. Mentee: Get My Mentor
    @GetMapping("/{menteeId}/mentor")
    public ResponseEntity<?> getMyMentor(@PathVariable UUID menteeId) {
        MentorMenteeMap map = menteeService.getMyMentor(menteeId);

        if (map == null) {
            return ResponseEntity.ok(Map.of("message", "No mentor assigned"));
        }

        return ResponseEntity.ok(
            Map.of(
                "mentorId", map.getMentor().getId(),
                "mentorName", map.getMentor().getName()
            )
        );
    }

    // 19. Mentee: Get Task History
    @GetMapping("/{menteeId}/task-history")
    public ResponseEntity<?> getTaskHistory(@PathVariable UUID menteeId) {
        List<TaskAssignment> list = menteeService.getHistory(menteeId);

        return ResponseEntity.ok(
            list.stream()
                .map(a -> Map.of(
                        "assignmentId", a.getId(),
                        "taskTitle", a.getTask().getTitle(),
                        "status", a.getStatus()
                ))
                .toList()
        );
    }

    // 20. Mentee: Get Pending Tasks
    @GetMapping("/{menteeId}/pending")
    public ResponseEntity<?> getPending(@PathVariable UUID menteeId) {
        List<TaskAssignment> list = menteeService.getPending(menteeId);

        return ResponseEntity.ok(
            list.stream()
                .map(a -> Map.of(
                        "assignmentId", a.getId(),
                        "taskTitle", a.getTask().getTitle(),
                        "status", a.getStatus()
                ))
                .toList()
        );
    }
}
