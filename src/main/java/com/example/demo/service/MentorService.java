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
public class MentorService {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final TaskAssignmentRepository assignmentRepository;
    private final MentorMenteeMapRepository mapRepository;

    public MentorService(UserRepository userRepository,
                         TaskRepository taskRepository,
                         TaskAssignmentRepository assignmentRepository,
                         MentorMenteeMapRepository mapRepository) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.assignmentRepository = assignmentRepository;
        this.mapRepository = mapRepository;
    }

    // 7. Get mentor’s mentees
    public List<MentorMenteeMap> getMyMentees(UUID mentorId) {
        User mentor = userRepository.findById(mentorId).orElseThrow();
        return mapRepository.findByMentor(mentor);
    }

    // 8. Create task
    public Task createTask(UUID mentorId, Task task) {
        User mentor = userRepository.findById(mentorId).orElseThrow();
        task.setMentor(mentor);
        return taskRepository.save(task);
    }

    // 9. Get mentor’s tasks
    public List<Task> getMyTasks(UUID mentorId) {
        User mentor = userRepository.findById(mentorId).orElseThrow();
        return taskRepository.findByMentor(mentor);
    }

    // 10. Assign task to mentee
    public TaskAssignment assignTask(UUID taskId, UUID menteeId) {
        Task task = taskRepository.findById(taskId).orElseThrow();
        User mentee = userRepository.findById(menteeId).orElseThrow();

        TaskAssignment assign = new TaskAssignment();
        assign.setTask(task);
        assign.setMentee(mentee);

        return assignmentRepository.save(assign);
    }

    // 11. Get all assigned tasks
    public List<TaskAssignment> getAssignedTasks(UUID mentorId) {
        User mentor = userRepository.findById(mentorId).orElseThrow();
        return assignmentRepository.findByTask_Mentor(mentor);
    }

    // 12. Pending approvals
    public List<TaskAssignment> getPending(UUID mentorId) {
        User mentor = userRepository.findById(mentorId).orElseThrow();
        return assignmentRepository.findByStatusAndTask_Mentor("COMPLETED_BY_MENTEE", mentor);
    }

    // 13. Confirm task completion
    public TaskAssignment confirmTask(UUID assignmentId) {
        TaskAssignment ta = assignmentRepository.findById(assignmentId).orElseThrow();
        ta.setStatus("CONFIRMED_BY_MENTOR");
        ta.setMentorConfirmedAt(LocalDateTime.now());
        return assignmentRepository.save(ta);
    }

    // 14. Delete task
    public void deleteTask(UUID taskId) {
        taskRepository.deleteById(taskId);
    }
}