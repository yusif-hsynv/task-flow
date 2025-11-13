package az.orient.tasks.mappers;

import az.orient.tasks.domain.dto.TaskDto;
import az.orient.tasks.domain.entities.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
