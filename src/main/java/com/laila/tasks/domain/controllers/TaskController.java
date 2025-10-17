package com.laila.tasks.domain.controllers;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.laila.tasks.domain.dto.TaskDto;
import com.laila.tasks.domain.entities.Task;
import com.laila.tasks.domain.mappers.TaskMapper;
import com.laila.tasks.domain.services.TaskService;

@RestController
@RequestMapping(path = "/api/task-lists/{task-list-id}/tasks")
public class TaskController {



    private final TaskService taskService;
    private final TaskMapper taskMapper;

    @Autowired
    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @GetMapping
    public List<TaskDto> listTasks(@PathVariable("task-list-id") UUID taskListId) {
        return taskService.listTasks(taskListId).stream()
                .map(taskMapper::toDto)
                .collect(Collectors.toList());
    }

    @PostMapping
    public TaskDto createTask(@PathVariable("task-list-id") UUID taskListId, @RequestBody TaskDto taskDto) {
        Task createdTask = taskService.createTask(taskListId,taskMapper.fromDto(taskDto));
        return taskMapper.toDto(createdTask);
    }

    @GetMapping("/{task-id}")
    public Optional<TaskDto> getTask(@PathVariable("task-list-id") UUID taskListId, @PathVariable("task-id") UUID taskId) {
        return taskService.getTask(taskId, taskListId).map(taskMapper::toDto);
    }

    @PutMapping("/{task-id}")
    public TaskDto updateTask(@PathVariable("task-list-id") UUID taskListId, @PathVariable("task-id") UUID taskId, @RequestBody TaskDto taskDto) {
        Task updatedTask = taskService.updateTask(taskId, taskListId, taskMapper.fromDto(taskDto));
        return taskMapper.toDto(updatedTask);
    }


    @DeleteMapping("/{task-id}")
    public void deleteTask(@PathVariable("task-list-id") UUID taskListId, @PathVariable("task-id") UUID taskId) {
        taskService.deleteTask(taskId, taskListId);
    }
    
    
}
