package com.laila.tasks.domain.services.Impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.laila.tasks.domain.entities.Task;
import com.laila.tasks.domain.entities.TaskList;
import com.laila.tasks.domain.entities.TaskPriority;
import com.laila.tasks.domain.entities.TaskStatus;
import com.laila.tasks.domain.repositories.TaskListRepo;
import com.laila.tasks.domain.repositories.TaskRepo;
import com.laila.tasks.domain.services.TaskService;

import jakarta.transaction.Transactional;


@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepo taskRepo;
    private final TaskListRepo taskListRepo;

    @Autowired
    public TaskServiceImpl(TaskRepo taskRepo, TaskListRepo taskListRepo) {
        this.taskRepo = taskRepo;
        this.taskListRepo = taskListRepo;
    }

    @Override
    public List<Task> listTasks(UUID taskListId) {
        return taskRepo.findByTaskListId(taskListId);
    }

    @Transactional
    @Override
    public Task createTask(UUID taskListId, Task task) {
        if (task.getId() != null) {
            throw new IllegalArgumentException("Task id already exists");
        }
        if (task.getTitle() == null) {
            throw new IllegalArgumentException("Task title is required");
        }

        if (task.getPriority() == null) {
            throw new IllegalArgumentException("Task priority is required");
        }

        TaskList taskList = taskListRepo.findById(taskListId)
                .orElseThrow(() -> new IllegalArgumentException("Task list not found"));
        LocalDateTime now = LocalDateTime.now();
        TaskPriority priority = Optional.ofNullable(task.getPriority()).orElse(TaskPriority.MEDIUM);
        Task newTask = new Task(null, task.getTitle(), task.getDescription(), task.getDueDate(), priority,
                TaskStatus.OPENED, now, now, taskList);
        return taskRepo.save(newTask);
    }

    @Override
    public Optional<Task> getTask(UUID taskId, UUID taskListId) {
        return taskRepo.findByIdAndTaskListId(taskId, taskListId);
    }

    @Transactional
    @Override
    public Task updateTask(UUID taskId, UUID taskListId, Task task) {
        if(task.getId()==null){
            throw new IllegalArgumentException("Task id is required");
        }
       
        if(task.getTitle()==null){
            throw new IllegalArgumentException("Task title is required");
        }
        if(task.getPriority()==null){
            throw new IllegalArgumentException("Task priority is required");
        }

    

        Task existingTask = getTask(taskId, taskListId).orElseThrow(() -> new IllegalArgumentException("Task not found"));
        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setDueDate(task.getDueDate());
        existingTask.setPriority(task.getPriority());
        existingTask.setStatus(task.getStatus());
        existingTask.setUpdatedAt(LocalDateTime.now());

        return taskRepo.save(existingTask);
    }


    @Transactional
    @Override
    public void deleteTask(UUID taskId, UUID taskListId) {
        taskRepo.deleteByIdAndTaskListId(taskId, taskListId);
    }

}
