package com.taskmanager.Service.impl;

import com.taskmanager.Modal.Task;
import com.taskmanager.Repository.TaskRepository;
import com.taskmanager.Service.TaskService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    @Override
    public Task createTask(@Valid Task task){
        task.setCompleted(false);
        if(task.getId() !=null) throw new IllegalArgumentException("Task id is auto genereated");
    return  taskRepository.save(task);
    }

    @Override
    public Task getTaskById(Long id) {
        Task task=taskRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Task not found with id"+id));
        return task;
    }

    @Override
    public Page<Task> getAllTasks(Pageable pageable) {
        Page<Task> tasks=taskRepository.findAll(pageable);
        return tasks;
    }



    @Override
    public List<Task> getTasksByHeading(String Heading) {
        return taskRepository.findByHeadingContaining(Heading);
    }

    @Override
    public Task updateTask(@Valid Task task,Long id) {
        Task findtask=taskRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Task not found with id"+id));
      findtask.setBody(task.getBody());
      findtask.setCompleted(false);
      findtask.setHeading(task.getHeading());
        return taskRepository.save(findtask);
    }

    @Override
    public Boolean deleteTaskById(Long id) {
        Task findtask=taskRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Task not found with id"+id));
taskRepository.delete(findtask);
        return true;
    }

    @Override
    public Boolean marksAsDoneById(Long id) {
        Task findtask=taskRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Task not found with id"+id));
findtask.setCompleted(true);
taskRepository.save(findtask);
        return true;
    }

    @Override
    public Boolean markAsUndoneById(Long id) {
        Task findtask=taskRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Task not found with id"+id));
        findtask.setCompleted(false);
        taskRepository.save(findtask);
        return true;
    }


}
