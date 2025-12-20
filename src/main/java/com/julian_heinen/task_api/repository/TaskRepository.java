package com.julian_heinen.task_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.julian_heinen.task_api.model.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // Wir erben CRUD-Methoden von JpaRepository und geben Task als Entity-Typ und
    // Long als ID-Typ an
}