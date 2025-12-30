package com.chidoriashi1990.learningspringboot.presentation.controller;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.chidoriashi1990.learningspringboot.usecase.task.CreateTaskUseCase;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final CreateTaskUseCase createTaskUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createTask(@RequestBody CreateTaskRequest request) {
        createTaskUseCase.execute(request.getTitle());
    }

    // リクエストボディ用クラス（内部クラスとして定義または別ファイル）
    @Data
    public static class CreateTaskRequest {
        private String title;
    }
}