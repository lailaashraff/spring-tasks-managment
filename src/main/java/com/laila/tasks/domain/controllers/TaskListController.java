package com.laila.tasks.domain.controllers;

import java.util.List;
import java.util.UUID;
import java.util.Optional;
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

import com.laila.tasks.domain.dto.TaskListDto;
import com.laila.tasks.domain.entities.TaskList;
import com.laila.tasks.domain.mappers.TaskListMapper;
import com.laila.tasks.domain.services.TaskListService;

@RestController
@RequestMapping(path = "/api/task-lists")
public class TaskListController {

    final TaskListService taskListService;
    final TaskListMapper taskListMapper;

    @Autowired
    public TaskListController(TaskListService taskListService, TaskListMapper taskListMapper) {
        this.taskListService = taskListService;
        this.taskListMapper = taskListMapper;
    }

    @GetMapping
    public List<TaskListDto> listTaskLists() {
        return taskListService.listTaskLists().stream()
                .map(taskListMapper::toDto)
                .collect(Collectors.toList());
    }

    @PostMapping
    public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto) {
        TaskList createdTaskList = taskListService.createTaskList(taskListMapper.fromDto(taskListDto));
        return taskListMapper.toDto(createdTaskList);
    }

    @GetMapping("/{task-list-id}")
    public Optional<TaskListDto> getTaskListById(@PathVariable("task-list-id") UUID taskListId) {
        return taskListService.getTaskListById(taskListId).map(taskListMapper::toDto);
    }

    @PutMapping("/{task-list-id}")
    public TaskListDto updateTaskList(@PathVariable("task-list-id") UUID taskListId, @RequestBody TaskListDto taskListDto) {
        TaskList updatedTaskList = taskListService.updateTaskList(taskListId, taskListMapper.fromDto(taskListDto));
        return taskListMapper.toDto(updatedTaskList);
    }

    @DeleteMapping("/{task-list-id}")
    public void deleteTaskList(@PathVariable("task-list-id") UUID taskListId) {
        taskListService.deleteTaskList(taskListId);
    }
}
