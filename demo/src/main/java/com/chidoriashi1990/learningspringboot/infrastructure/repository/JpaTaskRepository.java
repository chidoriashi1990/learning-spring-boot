package com.chidoriashi1990.learningspringboot.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chidoriashi1990.learningspringboot.infrastructure.entity.TaskDto;

@Repository
public interface JpaTaskRepository extends JpaRepository<TaskDto, String> {
}