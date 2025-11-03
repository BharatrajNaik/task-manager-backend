package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3000") 
public class TaskController {

    // --- FIX 1: UNCOMMENTED, CORRECTED REPOSITORY DECLARATION ---
    @Autowired 
    private TaskRepository taskRepository;

    // --- READ OPERATION: GET /api/tasks ---
    @GetMapping
    public List<Task> getAllTasks() {
        // FIX 2: Return actual data, not a temporary empty list
        return taskRepository.findAll(); 
    }

    // --- CREATE OPERATION: POST /api/tasks ---
    @PostMapping // Handles POST requests
    public Task createTask(@RequestBody Task task) { 
        return taskRepository.save(task); // FIX 3: Actual save logic
    }
    
    // UPDATE Operation: PUT /api/tasks/{id}
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task taskDetails) {
        // Find the existing task by ID using the Repository
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found for this id :: " + id));

        // Update fields (we only care about completion status for now)
        task.setCompleted(taskDetails.isCompleted());
        task.setTitle(taskDetails.getTitle());

        // Save the updated task back to the database
        return taskRepository.save(task);
    }

    // DELETE Operation: DELETE /api/tasks/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        // Find the task to ensure it exists before deleting
        taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found for this id :: " + id));

        taskRepository.deleteById(id);
        // Return HTTP 204 No Content, indicating successful deletion
        return ResponseEntity.noContent().build();
    }
}