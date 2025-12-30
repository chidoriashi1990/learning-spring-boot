package com.chidoriashi1990.learningspringboot.usecase.task;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.chidoriashi1990.learningspringboot.domain.model.Task;
import com.chidoriashi1990.learningspringboot.domain.repository.TaskRepository;

@Service
@RequiredArgsConstructor
public class CreateTaskUseCase {
    private final TaskRepository taskRepository;

    @Transactional
    public void execute(String title) {
        // 1. ドメインオブジェクトの生成（ビジネスルールの適用）
        Task newTask = Task.create(title);

        // 2. リポジトリを使って保存
        taskRepository.save(newTask);
    }
}