package com.collen.timeTrack.dto;

import com.collen.timeTrack.entities.Member;
import com.collen.timeTrack.entities.Status;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TaskDto {
    private String title;
    private String description;
    private Status status;

    private LocalDate dueDate;
    private LocalDateTime createdDate;
}
