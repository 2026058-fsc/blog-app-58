package com.example.blog_app;

import java.util.List;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class BlogRepository{
    private final JdbcClient jdbcClient;

    public BlogRepository(JdbcClient jdbcClient){
        this.jdbcClient = jdbcClient;
    }

    public List<Blog> findAll(){
        return jdbcClient.sql("SELECT id, title, body, created_at FROM blogs ORDER BY id DESC")
        .query(Blog.class) // SQLの結果をBlogクラスに入れて返す
        .list();
    }

    public Blog findById(int id){ 
        return jdbcClient.sql("SELECT id, title, body, created_at FROM blogs WHERE id = :id") // 一件だけ記事を取得する
        .param("id",id) // バインド…　:id（プレースホルダ）に値を入れる
        .query(Blog.class) // マッピング…　結果をBlogオブジェクトへ変換 
        .single(); // １件のみ該当（０件、２件以上は例外処理）、例外を投げたくない　→　optional()を使う
    }

    public void save(Blog blog){  // バインドと更新
        jdbcClient.sql("INSERT INTO blogs (title, body, created_at) VALUES (:title, :body, NOW())") // blogsテーブルに新しい記事をINSERT、それぞれの変数にBlogオブジェクトの値を入れ（serviceで作ったBlogオブジェクト）、created_atには現在時刻（NOW()）を入れる
        .param("title", blog.getTitle())
        .param("body", blog.getBody())
        .update(); // INSERT,UPDATE,DELETEを実行する（SELECTはquery()）
    }
}
