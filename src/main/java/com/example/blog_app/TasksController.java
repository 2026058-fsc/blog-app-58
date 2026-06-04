package com.example.blog_app;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TasksController {
    @GetMapping("/blogs")
    public String blogs(){
        return "blogs";
    }
}
