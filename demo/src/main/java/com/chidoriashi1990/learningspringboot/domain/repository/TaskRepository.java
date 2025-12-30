package com.chidoriashi1990.learningspringboot.domain.repository;

import com.chidoriashi1990.learningspringboot.domain.model.Task;

/**
 * リポジトリのインターフェース (ドメイン層)
 * 技術的詳細（JPAなど）は含まない
 */
public interface TaskRepository {
    void save(Task task);
}