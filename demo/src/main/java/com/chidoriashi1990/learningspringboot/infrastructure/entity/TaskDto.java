package com.chidoriashi1990.learningspringboot.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * データモデル（JPAエンティティ）
 * DBテーブルの構造と1対1で対応する。
 */
@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDto {
    @Id
    private String id;
    private String title;
    private String status;
    private LocalDateTime createdAt;
}