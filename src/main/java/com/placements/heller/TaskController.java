package com.placements.heller;

import java.util.List;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class TaskController 
{
    //private final DataRepository dataRepository;
    private final TaskService taskService;

//
    @Autowired
    public TaskController(TaskService taskService)
    {
        this.taskService = taskService;
        //this.dataRepository = dataRepository;
    }

    @GetMapping("/tasks/filter")
    public ResponseEntity<ResponseAPI<Page<DTOResponse>>> filterTask(@RequestParam boolean completed,@RequestParam(defaultValue = "0")int page,@RequestParam(defaultValue = "5")int size)
    {
        Pageable pageable=PageRequest.of(page,size,Sort.by("id"));
        Page<Task> pageVar=taskService.findTaskByCompleted(completed,pageable);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseAPI<Page<DTOResponse>>(true, "Paging of tasks as per applied filters completed successfully", pageVar.map(task->taskService.convertToDTO(task))));
        //return new ResponseAPI<>(true, "Search results fetched successfully", pageVar);
    }

    @GetMapping("/tasks/search")
    public ResponseEntity<ResponseAPI<Page<DTOResponse>>> searchTaskByTitleContaining(@RequestParam String title,@RequestParam(defaultValue = "0")int page,@RequestParam(defaultValue = "5")int size)
    {
        Pageable pageable=PageRequest.of(page,size,Sort.by("id"));
        Page<Task> pageVar=taskService.searchTaskByTitle(title,pageable);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseAPI<Page<DTOResponse>>(true, "searching and paging of tasks as per filtering completed successfully", pageVar.map(task->taskService.convertToDTO(task))));
        //return new ResponseAPI<>(true, "Search results fetched successfully", pageVar);
    }

    @GetMapping("/tasks/page")
    public ResponseEntity<ResponseAPI<Page<DTOResponse>>> getAllTasks(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5")int size)
    {
        Pageable pageable= PageRequest.of(page,size,Sort.Direction.ASC,"id");
        Page <Task> pageVar=taskService.findAll(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseAPI<Page<DTOResponse>>(true, "Task fetched successfully as per paging",pageVar.map(task->taskService.convertToDTO(task))));
        //return new ResponseAPI<Page<Task>>(true, "Page fetched successfully", pageVar);
    }
    
    @PostMapping("/tasks")
    public ResponseEntity<ResponseAPI<DTOResponse>> addTask(@Valid @RequestBody DTORequest task) 
    {
        DTOResponse addedTask=taskService.addTask(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseAPI<DTOResponse>(true, "Task created successfully", addedTask));   
    }    

    /*@GetMapping("/tasks")
    public ResponseAPI<List<DTOResponse>> getTasks()
    {
        List<DTOResponse> task_list=taskService.getAllTasks();
        return new ResponseAPI<List<DTOResponse>>(true, "Tasks list fetched successfully", task_list);
    }*/

    @GetMapping("/tasks/{id}")
    public ResponseEntity<ResponseAPI<DTOResponse>> getTaskByID(@PathVariable int id)
    {
        DTOResponse task=taskService.getTaskById(id);
        //if(task!=null)
        //{
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseAPI<DTOResponse>(true, "Task fetched successfully", task));
        //}
        /*Task return_Task=taskService.getTaskById(id);
        if(return_Task==null)
        {
            //System.out.println("Task with Id : "+id+" not found");
            return null; //Replace with exception which gives status error and String feedback of ID not being
        }
        else
        {
            return return_Task;
        }*/
       //return new ResponseAPI<Task>(false, "Fetching Task failed, no mapping for requested Id : "+id+"found", null);
    }

    @PutMapping("/tasks/{id}")
    public ResponseEntity<ResponseAPI<DTOResponse>> updateTask(@PathVariable int id,@Valid @RequestBody DTORequest task)
    {
        DTOResponse updated_task=taskService.updateTask(id, task);
        //if(updated_task!=null)
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseAPI<>(true, "Task updated successfully", updated_task));
        //else
            //return new ResponseAPI<Task>(false, "Task updation failed, no mapping to requested Id : "+id+"found", null);
        //Task return_task=taskService.updateTask(id, task);
        //return return_task;//Replace with exception which gives status error and String feedback of ID not being found
    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<ResponseAPI<Void>> deleteTask(@PathVariable int id)
    {
        taskService.deleteTask(id);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseAPI<Void>(true, "Task deleted successfully", null));
        //if(taskService.deleteTask(id)==true)
        //{
        //needs fixing
            //return new ResponseAPI<Void>(true,"Task deleted successfully", null);
        //}
        //else
        //{
        //    return new ResponseAPI<Void>(false, "Task deletetion failed, no mapping found to requested id :"+id, null);
        //}

        /*Task deletedTask=taskService.getTaskById(id); //Replace with exception which gives status error and String feedback of ID not being found
        if(deletedTask!=null)
        {
            taskService.deleteTask(id);
            return ("Task with id : "+id+" deleted successfully");
        }
        else 
        {
            return("Task with id :  "+id+" not found, deletetion failed");
        }*/
    }
}