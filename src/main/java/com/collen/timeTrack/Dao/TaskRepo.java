package com.collen.timeTrack.Dao;

import com.collen.timeTrack.entities.Member;
import com.collen.timeTrack.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepo extends JpaRepository<Task, String> {
    @Query("select t from Task t where t.assignedUserId = ?1")
    List<Task> getAssignedToMe(Member assignedUserId);
}
