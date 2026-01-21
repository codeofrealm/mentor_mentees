package com.example.demo.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Task;
import com.example.demo.model.TaskAssignment;
import com.example.demo.model.User;

public interface TaskAssignmentRepository extends JpaRepository<TaskAssignment, UUID> {

    List<TaskAssignment> findByMentee(User mentee);

    List<TaskAssignment> findByTask(Task task);

    List<TaskAssignment> findByTask_Mentor(User mentor);

    List<TaskAssignment> findByStatusAndTask_Mentor(String status, User mentor);
}

