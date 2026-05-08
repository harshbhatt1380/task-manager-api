package com.placements.heller;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public class TaskService 
{
    @Autowired
    private DataRepository dataRepository;
    //private int genId=1;
    //private List<Task> tasks = new ArrayList<>();
    
    //DTOResponse responseEntity;
    public DTOResponse convertToDTO(Task task)
    {
        return new DTOResponse(task.getId(), task.getTitle(), task.isCompleted());
    }
    public Page<Task> findAll(Pageable pageable)
    {
        return dataRepository.findAll(pageable);
    }

    public Page<Task> findTaskByCompleted(boolean completed,Pageable pageable)
    {
        return dataRepository.findByCompleted(completed,pageable);
    }

    public Page<Task> searchTaskByTitle(String title,Pageable pageable)
    {
        return dataRepository.findByTitleContaining(title, pageable);
    }

    public DTOResponse addTask(DTORequest task)
    {

        Task taskEntity=new Task();
        //taskEntity.setId(genId);
        taskEntity.setTitle(task.getTitle());
        taskEntity.setCompleted(task.isCompleted());
        taskEntity=dataRepository.save(taskEntity);
        //tasks.add(taskEntity);
        //genId++;
        return convertToDTO(taskEntity);//taskEntity.getId(), taskEntity.getTitle(), taskEntity.isCompleted());
        //System.out.println("Task added successfully");
        
        //return task;
    }

    public List<DTOResponse> getAllTasks()
    {
        List<DTOResponse> responseList=new ArrayList<>();
        //List<Task> taskList=new ArrayList<>();
        List<Task> taskList=dataRepository.findAll();
        for(Task task:taskList)
        {
            responseList.add(convertToDTO(task));
        }
        return(responseList);
    }

    public DTOResponse getTaskById(int id)
    {
        //Task taskEntity=new Task();
        Optional<Task> task=dataRepository.findById(id);
        if(task.isPresent())
        {
            Task taskEntity=task.get();
            return convertToDTO(taskEntity);
            //return new DTOResponse(taskEntity.getId(),taskEntity.getTitle() , taskEntity.isCompleted());
        }
        /*for(Task task:tasks)
        {
            if(task.getId()==id)
            {
                //System.out.println("Task with id: "+id+" found");
                return new DTOResponse(task.getId(), task.getTitle(), task.isCompleted());
            }
        }*/
        //System.out.println("No task with id: "+id+" was found");
        //return null;
        throw new TaskNotFoundException("No task with given Id : "+id+" found,thus fetching task failed");
    }

    /*public Task internalGetTaskById(int id)
    {
        for(Task task:tasks)
        {
            if(task.getId()==id)
            {
                //System.out.println("Task with id: "+id+" found");
                return task;
            }
        }
        //System.out.println("No task with id: "+id+" was found");
        //return null;
        throw new TaskNotFoundException("No task with given Id : "+id+"found,thus fetching task failed");
    }*/

    public DTOResponse updateTask(int id,DTORequest updatedTask)
    {
         Optional<Task> task=dataRepository.findById(id);
        if(task.isPresent())
        {
            Task taskEntity=task.get();
            taskEntity.setTitle(updatedTask.getTitle());
            taskEntity.setCompleted(updatedTask.isCompleted());
            taskEntity=dataRepository.save(taskEntity);
            return convertToDTO(taskEntity);
            //return new DTOResponse(taskEntity.getId(), taskEntity.getTitle(), taskEntity.isCompleted());
        }
        throw new TaskNotFoundException("No task with given Id : "+id+" found, thus modifying task failed");
        /*Task task=internalGetTaskById(id);
        //if(task!=null)
        //{
            task.setTitle(updatedTask.getTitle());
            task.setCompleted(updatedTask.isCompleted());
            return new DTOResponse(id, task.getTitle(), task.isCompleted());*/
        //}
        /*else
        {
            addTask(task);    
        }*/
        /*for(Task task:tasks)
        {
            if(task.getId()==id)
            {
                task.setTitle(updatedTask.getTitle());
                task.setCompleted(updatedTask.isCompleted());
                return(task);
            }
        }*/
        //System.out.println("Task not found");
        //return null;
        //throw new TaskNotFoundException("No task with given Id : "+id+" found,thus modifying task failed");
    }

    public void deleteTask(int id)
    {
        Optional<Task> task=dataRepository.findById(id);
        if(task.isPresent())
        {
            dataRepository.deleteById(id);
            return;
        }
        /*Iterator<Task> it = tasks.iterator();
        while(it.hasNext())
        {
            Task task = it.next();
            if(task.getId()==id)
            {
                it.remove();
                return;
            }
        }*/
        //return false;
        throw new TaskNotFoundException("No task with given Id : "+id+"  found,thus deleting task failed");
    }
}
