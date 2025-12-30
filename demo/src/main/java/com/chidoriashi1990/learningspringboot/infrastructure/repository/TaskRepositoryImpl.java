package com.chidoriashi1990.learningspringboot.infrastructure.repository;

import com.chidoriashi1990.learningspringboot.domain.model.Task;
import com.chidoriashi1990.learningspringboot.domain.repository.TaskRepository;
import com.chidoriashi1990.learningspringboot.infrastructure.entity.TaskDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * リポジトリの実装 (インフラ層)
 * ドメイン層のインターフェースを実装する
 */
@Repository
@RequiredArgsConstructor
public class TaskRepositoryImpl implements TaskRepository {
    private final JpaTaskRepository jpaTaskRepository;

    @Override
    public void save(Task task) {
        // ドメインモデル -> データモデル変換
        TaskDto dto = new TaskDto(task.getId(), task.getTitle(), task.getStatus(), task.getCreatedAt());
        jpaTaskRepository.save(dto);
    }
}