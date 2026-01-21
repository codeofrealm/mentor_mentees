package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.model.MentorMenteeMap;
import com.example.demo.model.Task;
import com.example.demo.model.TaskAssignment;
import com.example.demo.model.User;
import com.example.demo.repository.MentorMenteeMapRepository;
import com.example.demo.repository.TaskAssignmentRepository;
import com.example.demo.repository.TaskRepository;
import com.example.demo.repository.UserRepository;

@Service
public class MenteeService {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final TaskAssignmentRepository assignmentRepository;
    private final MentorMenteeMapRepository mapRepository;

    public MenteeService(UserRepository userRepository,
                         TaskRepository taskRepository,
                         TaskAssignmentRepository assignmentRepository,
                         MentorMenteeMapRepository mapRepository) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.assignmentRepository = assignmentRepository;
        this.mapRepository = mapRepository;
    }

    // 15. Get mentee tasks
    public List<TaskAssignment> getMyTasks(UUID menteeId) {
        User mentee = userRepository.findById(menteeId).orElseThrow();
        return assignmentRepository.findByMentee(mentee);
    }

    // 16. View task details
    public Task getTask(UUID taskId) {
        return taskRepository.findById(taskId).orElseThrow();
    }

    // 17. Mark task completed
    public TaskAssignment markCompleted(UUID assignmentId) {
        TaskAssignment ta = assignmentRepository.findById(assignmentId).orElseThrow();
        ta.setStatus("COMPLETED_BY_MENTEE");
        ta.setMenteeCompletedAt(LocalDateTime.now());
        return assignmentRepository.save(ta);
    }

    // 18. Get my mentor
    public MentorMenteeMap getMyMentor(UUID menteeId) {
        User mentee = userRepository.findById(menteeId).orElseThrow();
        return mapRepository.findByMentee(mentee).orElse(null);
    }

    // 19. Task history
    public List<TaskAssignment> getHistory(UUID menteeId) {
        User mentee = userRepository.findById(menteeId).orElseThrow();
        return assignmentRepository.findByMentee(mentee);
    }

    // 20. Get pending tasks
    public List<TaskAssignment> getPending(UUID menteeId) {
        User mentee = userRepository.findById(menteeId).orElseThrow();
        return assignmentRepository.findByMentee(mentee)
                .stream()
                .filter(t -> t.getStatus().equals("ASSIGNED"))
                .toList();
    }
}