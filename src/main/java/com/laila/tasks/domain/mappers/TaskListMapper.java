package com.laila.tasks.domain.mappers;

import com.laila.tasks.domain.dto.TaskListDto;
import com.laila.tasks.domain.entities.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
