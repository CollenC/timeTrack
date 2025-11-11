package com.collen.timeTrack.service;

import com.collen.timeTrack.Dao.TaskRepo;
import com.collen.timeTrack.Dao.UserRepo;
import com.collen.timeTrack.Exception.NotFoundException;
import com.collen.timeTrack.dto.TaskDto;
import com.collen.timeTrack.entities.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.collen.timeTrack.entities.Status.IN_PROGRESS;

@Service
public class TaskService {


    @Autowired
    TaskRepo taskRepo;

    @Autowired
    AuthService authService;

    @Autowired
    UserRepo userRepo;

    public String createTask(TaskDto taskDto){
        var auth =(Jwt) authService.getLoggedInUserDetails();

        var user = userRepo.findById(auth.getClaim("id")).orElseThrow(NotFoundException::new);
        Task task = new Task();
        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
        task.setStatus(IN_PROGRESS);
        task.setAssignedUserId(user);
        task.setDueDate(taskDto.getDueDate());
        taskRepo.save(task);
        return "created";
    }

    public List<Task> getAllImAssigned(){
        var auth =(Jwt) authService.getLoggedInUserDetails();

        var user = userRepo.findById(auth.getClaim("id")).orElseThrow(NotFoundException::new);
        return taskRepo.getAssignedToMe(user);
    }
}
