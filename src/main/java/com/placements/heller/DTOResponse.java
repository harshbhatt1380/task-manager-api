package com.placements.heller;

public class DTOResponse
{
    private int id;
    private String title;
    private boolean completed;

    public DTOResponse(int id,String title,boolean completed)//int id,String title,boolean completed)
    {
        this.id=id;
        this.title=title;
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
