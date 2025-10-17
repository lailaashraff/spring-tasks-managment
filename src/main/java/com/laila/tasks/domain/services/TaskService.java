package com.laila.tasks.domain.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.laila.tasks.domain.entities.Task;

public interface TaskService {

    List<Task> listTasks(UUID taskListId);

    Task createTask(UUID taskListId, Task task);

    Optional<Task> getTask(UUID taskId, UUID taskListId);

    Task updateTask(UUID taskId, UUID taskListId, Task task);


    void deleteTask(UUID taskId, UUID taskListId);

}
