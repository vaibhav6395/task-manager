package com.taskmanager.Repository;

import com.taskmanager.Modal.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByHeadingContaining(String heading);

}
