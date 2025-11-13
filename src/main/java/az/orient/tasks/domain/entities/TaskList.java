package az.orient.tasks.domain.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Entity
@Table(name = "task_lists")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskList { //sup
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    //Bir TaskList → Çox Task
    //Əlaqə Task sinfindəki taskList adlı field vasitəsilə idarə olunur.
    @OneToMany(mappedBy = "taskList", cascade = {CascadeType.REMOVE, CascadeType.PERSIST})
    private List<Task> tasks;
    //Əgər TaskList-i silsek, Hibernate həmin TaskList-ə aid bütün Task-ları da avtomatik siləcək -> Remove
    //Parent-i saxlayanda child-lar da yazılır -> Persist

    @Column(name = "created", nullable = false)
    private LocalDateTime created;

    @Column(name = "updated", nullable = false)
    private LocalDateTime updated;
}
