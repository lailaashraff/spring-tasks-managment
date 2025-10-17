package com.laila.tasks.domain.services.Impl;


import com.laila.tasks.domain.entities.TaskList;
import com.laila.tasks.domain.repositories.TaskListRepo;
import com.laila.tasks.domain.services.TaskListService;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskListServiceImpl implements TaskListService {

    final TaskListRepo taskListRepo;


    @Autowired
    public TaskListServiceImpl(TaskListRepo taskListRepo) {
        this.taskListRepo = taskListRepo;
    }

    @Override
    public List<TaskList> listTaskLists() {
        return taskListRepo.findAll();
    }

    @Override
    public TaskList createTaskList(TaskList taskList) {
        if(taskList.getId()!=null){
            throw new IllegalArgumentException("TaskList id already exists");
        }
        if(taskList.getTitle()==null){
            throw new IllegalArgumentException("TaskList title is required");
        }
        LocalDateTime now = LocalDateTime.now();
       return taskListRepo.save(new TaskList(null,taskList.getTitle(), taskList.getDescription(),now,now,null));
    }

    @Override
    public Optional<TaskList> getTaskListById(UUID id) {
        return taskListRepo.findById(id);
    }

    @Transactional
    @Override
    public TaskList updateTaskList(UUID id, TaskList taskList) {

        if(taskList.getId()==null){
            throw new IllegalArgumentException("TaskList id is required");
        }
        if(!Objects.equals(taskList.getId(),id)){
            throw new IllegalArgumentException("TaskList edit not allowed");
        }
        TaskList existingTaskList = getTaskListById(id).orElseThrow(() -> new IllegalArgumentException("TaskList not found"));
        existingTaskList.setTitle(taskList.getTitle());
        existingTaskList.setDescription(taskList.getDescription());
        existingTaskList.setUpdatedAt(LocalDateTime.now());
        return taskListRepo.save(existingTaskList);
    }

    @Override
    public void deleteTaskList(UUID id) {
        taskListRepo.deleteById(id);
    }


}
