package com.placements.heller;

public class ResponseAPI<T> 
{
    private boolean status;
    private String message;
    private T data;

    ResponseAPI(boolean status,String message,T data)
    {
        this.status=status;
        this.message=message;
        this.data=data;
    }

    public boolean getStatus()
    {
        return status;
    }

    public String getMessage()
    {
        return message;
    }

    public T getData()
    {
        return data;
    }
}
