package com.collen.timeTrack.controller;

import com.collen.timeTrack.dto.TaskDto;
import com.collen.timeTrack.entities.Task;
import com.collen.timeTrack.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/task")
public class TaskController {

    @Autowired
    TaskService taskService;

    @PostMapping
    public String create(@RequestBody TaskDto taskDto){
        return taskService.createTask(taskDto);
    }

    @GetMapping
    public List<Task> getAllImAssigned(){
        return taskService.getAllImAssigned();
    }
}
