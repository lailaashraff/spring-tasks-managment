package com.laila.tasks.domain.mappers.impl;

import com.laila.tasks.domain.dto.TaskListDto;
import com.laila.tasks.domain.entities.Task;
import com.laila.tasks.domain.entities.TaskList;
import com.laila.tasks.domain.entities.TaskStatus;
import com.laila.tasks.domain.mappers.TaskListMapper;
import com.laila.tasks.domain.mappers.TaskMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TaskListMapperImpl implements TaskListMapper {

    private final TaskMapper taskMapper;

    public TaskListMapperImpl(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        return new TaskList(
          taskListDto.id(),
          taskListDto.title(),
          taskListDto.description(),
                null,
                null,
                Optional.ofNullable(taskListDto.tasks())
                        .map(tasks -> tasks.stream().map(taskMapper::fromDto).toList()).
                        orElse(null)

        );
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        return new TaskListDto(
          taskList.getId(),
          taskList.getTitle(),
          taskList.getDescription(),
         Optional.ofNullable(taskList.getTasks()).
                 map(List::size).orElse(0),
                calculateProgress(taskList.getTasks()),
                Optional.ofNullable(taskList.getTasks())
                        .map(tasks -> tasks.stream().map(taskMapper::toDto).toList()).
                        orElse(null)


        );
    }

    public Double calculateProgress(List<Task> tasks){
        if(tasks==null || tasks.isEmpty()){
            return null;
        }
        long closedTasks=tasks.stream().filter(task->task.getStatus().equals(TaskStatus.CLOSED)).count();

        return (double) (closedTasks/tasks.size());
    }
}
