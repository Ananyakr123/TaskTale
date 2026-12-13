
package com.tasktale.controller;

import com.tasktale.config.DatabaseConfig;
import com.tasktale.model.Task;
import com.tasktale.service.TaskService;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController() {
        this.taskService = new TaskService();
    }
@GetMapping 
public ResponseEntity<List<Task>> getAllTasks(){
    List<Task> li;
    try {
        li = taskService.getAllTasks();
        return ResponseEntity.ok(li);
    } catch (Exception e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
return null;


}
    @PostMapping
    public ResponseEntity<Task> addTask(@RequestBody Task task) {

        try {

            Task savedTask = taskService.addTask(task);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(savedTask);

        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .badRequest()
                    .build();

        }
    }


    @GetMapping("/{id}")
public ResponseEntity<Task> getTaskById(@PathVariable("id") Long id) {

    Task task = taskService.getTaskById(id);

    if (task == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(task);
}

@PutMapping("/{id}")
public ResponseEntity<Task> updateTask(
        @PathVariable("id") Long id,
        @RequestBody Task updatedTask) {

    try {
        Task task = taskService.updateTask(id, updatedTask);

        if (task == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(task);

    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().build();
    }
}
@PatchMapping("/{id}/complete")
public ResponseEntity<Task> completeTask(
        @PathVariable("id") Long id) {

    Task task = taskService.completeTask(id);

    if (task == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(task);
}
@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteTask(
        @PathVariable("id") Long id) {

    boolean deleted = taskService.deleteTask(id);

    if (!deleted) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.noContent().build();
}

}
