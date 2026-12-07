package com.taskmanager.controller;

import com.taskmanager.Modal.Task;
import com.taskmanager.Service.TaskService;
import com.taskmanager.utils.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class TaskController {


    private final TaskService taskService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<Task>> createTask(@Valid @RequestBody Task task){
taskService.createTask(task);
return ResponseEntity.status(HttpStatus.CREATED).body( new ApiResponse<>(HttpStatus.CREATED,"Task created Sucessfully",task));
    }


@GetMapping("/{id}")
public ResponseEntity<ApiResponse<Task>> getTaskById(@PathVariable Long id){
          Task task=  taskService.getTaskById(id);
      return  ResponseEntity.status(HttpStatus.OK).body( new ApiResponse<>(HttpStatus.OK,"Task found",task));
}

@GetMapping("/tasks")
    public ResponseEntity<ApiResponse<Page<Task>>> getAllTasks(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue ="10") int size, @RequestParam(defaultValue = "id") String SortBY){
    if (page < 0) {
        throw new IllegalArgumentException("Page number cannot be negative");
    }

    if (size <= 0 || size > 100) {
        throw new IllegalArgumentException(
                "Page size must be between 1 and 100"
        );
    }

    List<String> allowedFields = List.of(
            "id", "heading", "completed", "createdAt"
    );

    if (!allowedFields.contains(SortBY)) {
        throw new IllegalArgumentException(
                "Invalid sorting field: " + SortBY
        );
    }
    Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by(SortBY).ascending()
    );
    Sort.Direction.valueOf(direction.toUpperCase())

    Page<Task> tasks=taskService.getAllTasks(pageable);
return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(HttpStatus.OK,"Fetched Sucessfully",tasks));
}


    @GetMapping("/search/{heading}")
    public ResponseEntity<ApiResponse<List<Task>>> getTaskByHeading(@PathVariable String heading){
        List<Task> task= taskService.getTasksByHeading(heading);
        return  ResponseEntity.status(HttpStatus.OK).body( new ApiResponse<>(HttpStatus.OK,"Task fetched sucessfully",task));
    }

    @PostMapping("/task/update/{id}")
    public  ResponseEntity<ApiResponse<Task>> updateTask(@PathVariable Long id,@Valid @RequestBody Task task){
       Task updatedtask= taskService.updateTask(task,id);
        return ResponseEntity.status(HttpStatus.OK).body( new ApiResponse<>(HttpStatus.OK,"Task updated Sucessfully",updatedtask));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Boolean>> deleteTask(@PathVariable Long id){
        Boolean deleted=taskService.deleteTaskById(id);
        return  ResponseEntity.status(HttpStatus.OK).body( new ApiResponse<>(HttpStatus.OK,"Deleted Sucessfull",deleted));

    }


    @PutMapping("/done/{id}")
    public ResponseEntity<ApiResponse<Boolean>> markAsCompleted(@PathVariable Long id){
        Boolean completed=taskService.marksAsDoneById(id);
        return  ResponseEntity.status(HttpStatus.OK).body( new ApiResponse<>(HttpStatus.OK,"Task is marked as Completed",completed));

    }

    @PutMapping("/undone/{id}")
    public ResponseEntity<ApiResponse<Boolean>> markasUncompleted(@PathVariable Long id){
        Boolean uncompleted=taskService.markAsUndoneById(id);
        return  ResponseEntity.status(HttpStatus.OK).body( new ApiResponse<>(HttpStatus.OK,"Task maked as uncompleted",uncompleted));

    }




}
