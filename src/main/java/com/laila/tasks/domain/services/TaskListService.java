package com.laila.tasks.domain.services;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.laila.tasks.domain.entities.TaskList;

public interface TaskListService {

    List<TaskList> listTaskLists();

    TaskList createTaskList(TaskList taskList);

    Optional<TaskList> getTaskListById(UUID id);

    TaskList updateTaskList(UUID id, TaskList taskList);

    void deleteTaskList(UUID id);
}
