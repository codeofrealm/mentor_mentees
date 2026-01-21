package com.example.demo.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Task;
import com.example.demo.model.User;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findByMentor(User mentor);
}
