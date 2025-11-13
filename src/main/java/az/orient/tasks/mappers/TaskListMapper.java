package az.orient.tasks.mappers;

import az.orient.tasks.domain.dto.TaskListDto;
import az.orient.tasks.domain.entities.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
