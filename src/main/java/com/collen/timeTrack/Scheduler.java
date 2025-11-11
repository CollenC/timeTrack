package com.collen.timeTrack;

import com.collen.timeTrack.Dao.TaskRepo;
import com.collen.timeTrack.entities.Status;
import com.collen.timeTrack.entities.Task;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class Scheduler {
    private static final Logger log = LoggerFactory.getLogger(Scheduler.class);

    @Autowired
    TaskRepo taskRepo;

    @Scheduled(cron = "0 0 * * * *")
    public void scheduleTaskUsingCronExpression() {
        var tasks = taskRepo.findAll();
        for (Task task :tasks){
            if(task.getDueDate().isBefore(LocalDate.now()) &&  task.getStatus() != Status.OVERDUE){
                task.setStatus(Status.OVERDUE);
                taskRepo.save(task);
            }
        }

    }
}
