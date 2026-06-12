package com.example.blog_app;

import java.util.List;
import org.springframework.stereotype.Service;

// Serviceの各メソッドは、Repositoryのメソッドをそのまま呼び出すか、呼び出す前に少しだけビジネスロジックを挟む役割を持っている  
@Service
public class BlogService{
    private final BlogRepository blogRepository;

    public BlogService(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    public List<Blog> findAll(){ // そのまま呼び出してRepositoryに任せている
        return blogRepository.findAll();
    }

    public Blog findById(int id){ // 同じ
        return blogRepository.findById(id);

    }

    public void create(String title, String body){ // Blogオブジェクトを作り、タイトルと本文をセットし、repositoryに渡す。RepositoryではSQLを実行してDBに保存する
        Blog blog = new Blog();
        blog.setTitle(title);
        blog.setBody(body);
        blogRepository.save(blog);
    }
}
