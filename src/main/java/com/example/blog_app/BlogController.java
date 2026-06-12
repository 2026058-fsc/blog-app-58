package com.example.blog_app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

// ＵＲＬを送りホーム画面を取得（Get）し、Postで処理する（２回）

@Controller
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    // 機能ごとにアノテーションを付ける（このURLにアクセスされたときの入り口）
    @GetMapping("/blogs")
    public String list(Model model){ // model… Springが自動で用意してくれるデータをHTMLに格納するための箱
        model.addAttribute("blogs", blogService.findAll()); // "blogs" というキー名で、blogService.findAll() の結果（記事一覧）をHTMLへ渡す
        return "list"; // ${blogs}で使用可能（EL記法）
    }
    // /blogs/detail?id=◯◯ にアクセスされた時の入口
    @GetMapping("blogs/detail")
    public String detail(@RequestParam int id, Model model){ 
        model.addAttribute("blog", blogService.findById(id)); // 一件だけ取得、${blog}で使える
        return "detail";
    }

    @GetMapping("/blogs/new") // 新規投稿ページを表示するだけの入り口（DB処理がいらない）
    public String newBlog(){
        return "new";
    }

    // フォームから送られたタイトルと本文を受け取り、記事を作成する処理
    @PostMapping("/blogs/create")
    public String create(@RequestParam String title, @RequestParam String body){
        // Service に処理を任せて DB に保存
        blogService.create(title, body);
        // 保存後は一覧ページにリダイレクト
        return "redirect:/blogs";
    }

}
