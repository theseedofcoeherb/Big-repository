package com.myblog.controller;

import com.myblog.dto.PageResult;
import com.myblog.dto.Result;
import com.myblog.model.Article;
import com.myblog.service.ArticleService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;

@RestController
@RequestMapping("/articles")
public class ArticleController {

    @Resource
    private ArticleService articleService;

    // POST /articles 创建文章
    @PostMapping
    public Result<Article> create(@RequestBody Article article){
        Article saved = articleService.create(article);
        return Result.ok(saved);
    }

    // GET /articles/{id} 查询单篇
    @GetMapping("/{id}")
    public Result<Article> getOne(@PathVariable Long id){
        Article article = articleService.getByIdOrThrow(id);
        return Result.ok(article);
    }

    // PUT /articles/{id} 更新
    @PutMapping("/{id}")
    public Result<Article> update(@PathVariable Long id, @RequestBody Article body){
        Article updated = articleService.updateArticle(id, body);
        return Result.ok(updated);
    }

    // DELETE /articles/{id} 删除
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id){
        articleService.deleteArticle(id);
        return Result.ok(null);
    }

    // GET /articles?keyword=xxx&page=1&size=5 搜索分页
    @GetMapping
    public Result<PageResult<Article>> list(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false, defaultValue = "1") long page,
            @RequestParam(required = false, defaultValue = "5") long size
    ){
        PageResult<Article> pageData = articleService.search(keyword, page, size);
        return Result.ok(pageData);
    }
}
