
package com.tasktale.repository;

import com.tasktale.config.DatabaseConfig;
import com.tasktale.model.Task;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    // 1. Fetch all tasks
    public List<Task> findAll() {

        List<Task> tasks = new ArrayList<>();

        String sql = "SELECT * FROM tasks";

        try (
            Connection con = DatabaseConfig.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Task task = new Task(
                    rs.getLong("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getBoolean("completed")
                );

                tasks.add(task);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching tasks", e);
        }

        return tasks;
    }

    // 2. Fetch a task by ID
    public Task findById(Long id) {

        String sql = "SELECT * FROM tasks WHERE id = ?";

        try (
            Connection con = DatabaseConfig.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Task(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getBoolean("completed")
                    );
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Error fetching task by ID", e);
        }

        return null;
    }

    // 3. Add a new task
    public Task save(Task task) {

        String sql = "INSERT INTO tasks (title, description, completed) VALUES (?, ?, ?)";

        try (
            Connection con = DatabaseConfig.getConnection();
            PreparedStatement ps = con.prepareStatement(
                sql,
                java.sql.Statement.RETURN_GENERATED_KEYS
            )
        ) {

            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setBoolean(3, false);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {
                        task.setId(rs.getLong(1));
                    }
                }

                task.setCompleted(false);

                return task;
            }

            throw new RuntimeException("Task was not inserted.");

        } catch (Exception e) {
            throw new RuntimeException("Database error while saving task", e);
        }
    }


    public Task update(Long id, Task updatedTask) {

        String sql = "UPDATE tasks SET title = ?, description = ? WHERE id = ?";
    
        try (
            Connection con = DatabaseConfig.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
    
            ps.setString(1, updatedTask.getTitle());
            ps.setString(2, updatedTask.getDescription());
            ps.setLong(3, id);
    
            int rowsAffected = ps.executeUpdate();
    
            if (rowsAffected > 0) {
                return findById(id);
            }
    
            return null;
    
        } catch (Exception e) {
            throw new RuntimeException("Error updating task", e);
        }
    }

    public Task markAsCompleted(Long id) {

        String sql = "UPDATE tasks SET completed = TRUE WHERE id = ?";
    
        try (
            Connection con = DatabaseConfig.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
    
            ps.setLong(1, id);
    
            int rowsAffected = ps.executeUpdate();
    
            if (rowsAffected > 0) {
                return findById(id);
            }
    
            return null;
    
        } catch (Exception e) {
            throw new RuntimeException("Error marking task as completed", e);
        }
    }

    public boolean delete(Long id) {

        String sql = "DELETE FROM tasks WHERE id = ?";
    
        try (
            Connection con = DatabaseConfig.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
    
            ps.setLong(1, id);
    
            int rowsAffected = ps.executeUpdate();
    
            return rowsAffected > 0;
    
        } catch (Exception e) {
            throw new RuntimeException("Error deleting task", e);
        }
    }
}
