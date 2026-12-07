package com.taskmanager.Service;

import com.taskmanager.Modal.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface TaskService {


        Task createTask(Task task);

        Task getTaskById(Long id);

    Page<Task> getAllTasks(Pageable pageable);

    List<Task> getTasksByHeading(String Heading);

    Task updateTask(Task task,Long id);

    Boolean deleteTaskById(Long id);

    Boolean marksAsDoneById(Long id);

    Boolean markAsUndoneById(Long id);







}
