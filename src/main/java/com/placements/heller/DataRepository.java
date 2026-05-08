package com.placements.heller;
//import java.util.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataRepository extends JpaRepository<Task,Integer>
{
    public Page<Task> findByCompleted(boolean completed,Pageable pageable);

    public Page<Task> findByTitleContaining(String title,Pageable pageable);

    //public List<Task> findByOrderByIdAsc();
}
