package com.placements.heller;

import jakarta.validation.constraints.NotBlank;

public class DTORequest 
{
    //private int id;

    @NotBlank(message="Title cannot be empty")
    private String title;

    private boolean completed;
    
    public void setTitle(String title)
    {
        this.title=title;
    }

    public void setCompleted(boolean completed)
    {
        this.completed=completed;
    }

    /*public int getId()
    {
        return id;
    }*/
    
    public String getTitle()
    {
        return title;
    }
    
    public boolean isCompleted()
    {
        return completed;
    }
}
