package com.laila.tasks.domain.mappers;

import com.laila.tasks.domain.dto.TaskDto;
import com.laila.tasks.domain.entities.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
