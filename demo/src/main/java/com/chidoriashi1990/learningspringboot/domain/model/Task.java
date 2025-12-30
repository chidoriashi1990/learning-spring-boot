package com.chidoriashi1990.learningspringboot.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Getter;

/**
 * タスク（ドメインエンティティ）
 * ビジネスルールと振る舞いを持つ。
 */
@Getter
public class Task {
    private final String id;
    private final String title;
    private final String status;
    private final LocalDateTime createdAt;

    // コンストラクタをprivateにし、生成メソッド(create)経由でのみインスタンス化を許可する
    private Task(String id, String title, String status, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.createdAt = createdAt;
    }

    /**
     * 新規タスク作成メソッド
     * ドメイン知識（初期ステータスはTODO、IDはUUID生成など）をここに集約する
     */
    public static Task create(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("タイトルは必須です");
        }
        return new Task(
                UUID.randomUUID().toString(),
                title,
                "TODO", // 初期ステータス
                LocalDateTime.now());
    }

    /**
     * DBからの再構成用メソッド
     */
    public static Task reconstruct(String id, String title, String status, LocalDateTime createdAt) {
        return new Task(id, title, status, createdAt);
    }
}