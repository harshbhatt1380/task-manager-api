package com.placements.heller;

public class TaskNotFoundException extends RuntimeException  
{
    TaskNotFoundException(String message)
    {
        super(message);
    }
}
