package com.task_service.Task_service.Repository;


import com.task_service.Task_service.Model.Task;
import jdk.jfr.Registered;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {


    Page findAll(Pageable pageable);

    Page findByAssigneeId(Long assigneeId, Pageable pageable);

    Page findByStatus(Task.TaskStatus status, Pageable pageable);
}
