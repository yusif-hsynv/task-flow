package az.orient.tasks.mappers.impl;

import az.orient.tasks.domain.dto.TaskListDto;
import az.orient.tasks.domain.entities.Task;
import az.orient.tasks.domain.entities.TaskList;
import az.orient.tasks.domain.entities.TaskStatus;
import az.orient.tasks.mappers.TaskListMapper;
import az.orient.tasks.mappers.TaskMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TaskListMapperImpl implements TaskListMapper {
    private final TaskMapper taskMapper;

//TaskList → TaskListDto çevrilərkən içindəki Task-lar → TaskDto çevrilir ve eksi.
    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        return new TaskList(
                taskListDto.id(),
                taskListDto.title(),
                taskListDto.description(),
                Optional.ofNullable(taskListDto.tasks()) //null olarsa, NullPointerException verməsin.
                        .map(tasks -> tasks.stream().map(taskMapper::fromDto)
                                .toList()).orElse(null),
                null,
                null
        );
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        return new TaskListDto(
                taskList.getId(),
                taskList.getTitle(),
                taskList.getDescription(),
                Optional.ofNullable(taskList.getTasks())//Əgər tasks boş deyilsə, siyahıdakı count sayını qaytarır.Boşdursa:0.
                        .map(List::size).orElse(0),
                calculateTaskListProgress(taskList.getTasks()),
               //Hər Task obyektini TaskDto-ya çevirir.
                Optional.ofNullable(taskList.getTasks())
                        .map(tasks -> tasks.stream().map(taskMapper::toDto).toList())
                        .orElse(null));
    }

    private Double calculateTaskListProgress(List<Task> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return null;
        }
        long closedTaskCount = tasks.stream().filter(task -> TaskStatus.CLOSED == task.getStatus()).count();
        return (double) closedTaskCount / tasks.size();
    }
    //Tasklarin neçə faizi tamamlanıb onu hesablayır.
    //5 tapşırıq var. 2-si CLOSED statusundadır. → progress = 2 / 5 = 0.4 (yəni 40%)

    //Hesablamaa metodu Mapper-də yerləşir,
    // çünki progress data bazada saxlanmır, dinamik olaraq yalnız DTO üçün hesablanır.
}
