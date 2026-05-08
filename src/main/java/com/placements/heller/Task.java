package com.placements.heller;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Task 
{
    //@Table
    //String name ="UserData";
    //private int nextId=1;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;

    private boolean completed;

    public Task()
    {
        //this.title=title;
        //this.completed=completed;
    }

    public void setId(int id)
    {
        this.id=id;
    }

    public void setTitle(String title)
    {
        this.title=title;
    }

    public void setCompleted(boolean completed)
    {
        this.completed=completed;
    }

    public int getId()
    {
        return id;
    }

    public String getTitle()
    {
        return title;
    }

    public boolean isCompleted()
    {
        return completed;
    }
}
