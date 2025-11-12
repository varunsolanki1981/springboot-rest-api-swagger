package com.swagger.openapi.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.swagger.openapi.entities.Task;

@Repository
public interface TaskRepository extends CrudRepository<Task, Integer> {

}
