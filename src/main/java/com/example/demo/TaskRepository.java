package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

// This interface automatically inherits all CRUD methods (save, findAll, etc.)
// Task is the entity it manages, Long is the type of the ID field.
public interface TaskRepository extends JpaRepository<Task, Long> {
}