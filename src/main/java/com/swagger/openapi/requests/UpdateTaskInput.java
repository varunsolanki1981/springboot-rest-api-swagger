package com.swagger.openapi.requests;

import java.util.Date;

import com.swagger.openapi.entities.TaskStatusEnum;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(title = "UpdateTaskInput", description = "Parameters required to update a task", required = true)
public record UpdateTaskInput(TaskStatusEnum status, Date dueDate) {

}
