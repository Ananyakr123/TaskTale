
package com.tasktale.service;

import java.util.List;

import com.tasktale.model.Task;
import com.tasktale.repository.TaskRepository;

public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService() {
        this.taskRepository = new TaskRepository();
    }

    public Task addTask(Task task) {

        if (task == null || task.getTitle() == null ||
            task.getTitle().trim().isEmpty()) {

            throw new IllegalArgumentException("Task title cannot be empty");
        }

        return taskRepository.save(task);
    }
    public List<Task> getAllTasks() {
    return taskRepository.findAll();
}

public Task getTaskById(Long id) {
    return taskRepository.findById(id);
}

public Task updateTask(Long id, Task updatedTask) {

    if (updatedTask == null ||
        updatedTask.getTitle() == null ||
        updatedTask.getTitle().trim().isEmpty()) {

        throw new IllegalArgumentException("Task title cannot be empty");
    }

    return taskRepository.update(id, updatedTask);
}
public Task completeTask(Long id) {
    return taskRepository.markAsCompleted(id);
}
public boolean deleteTask(Long id) {
    return taskRepository.delete(id);
}
}
