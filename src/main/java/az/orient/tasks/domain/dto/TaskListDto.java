package az.orient.tasks.domain.dto;

import java.util.List;
import java.util.UUID;

public record TaskListDto(
        UUID id,
        String title,
        String description,
        Integer count,  //həmin listdə neçə task olduğunu göstərir.
        Double progress, //tasklarin neçə faizi tamamlanıb onu göstərir.
        List<TaskDto> tasks
) {
}
