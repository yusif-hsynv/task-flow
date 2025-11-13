package az.orient.tasks.repositories;

import az.orient.tasks.domain.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    //Task-i gətirəndə həmişə bilmək lazımdır ki, o hansı TaskList-ə aiddir.

    // Verilən TaskList-in içində olan bütün Task-ları gətirir.
    List<Task> findByTaskListId(UUID taskListId);

    //Verilən TaskList-in içində ID-sinə görə müəyyən bir Task-ı tapır.
    Optional<Task> findByTaskListIdAndId(UUID taskListId, UUID id);

    void deleteByTaskListIdAndId(UUID taskListId, UUID id);
}
