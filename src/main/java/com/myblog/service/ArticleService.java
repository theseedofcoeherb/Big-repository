package com.myblog.service;

import com.myblog.dto.PageResult;
import com.myblog.model.Article;
import com.myblog.repository.ArticleMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import java.util.NoSuchElementException;

@Service
public class ArticleService extends ServiceImpl<ArticleMapper, Article> {

    // 新增文章
    public Article create(Article article){
        // 设置创建时间
        article.setCreatedAt(java.time.LocalDateTime.now());
        this.save(article);
        return article;
    }

    // 根据id查询单条
    public Article getByIdOrThrow(Long id){
        Article article = this.getById(id);
        if(article == null){
            // 抛出异常，交给ApiExceptionAdvice捕获返回404 Result
            throw new NoSuchElementException("article not found");
        }
        return article;
    }

    // 更新文章 PUT
    public Article updateArticle(Long id, Article updateBody){
        Article old = getByIdOrThrow(id);
        old.setTitle(updateBody.getTitle());
        old.setContent(updateBody.getContent());
        this.updateById(old);
        return old;
    }

    // 删除
    public void deleteArticle(Long id){
        getByIdOrThrow(id);
        this.removeById(id);
    }

    // ⭐复用Week7搜索分页：同时搜索标题title和content内容
    public PageResult<Article> search(String keyword, long page, long size){
        LambdaQueryWrapper<Article> qw = new LambdaQueryWrapper<>();
        if(keyword != null && !keyword.trim().isEmpty()){
            // title like xxx OR content like xxx
            qw.like(Article::getTitle, keyword)
                    .or()
                    .like(Article::getContent, keyword);
        }
        Page<Article> mpPage = this.baseMapper.selectPage(new Page<>(page, size), qw);
        return PageResult.of(mpPage);
    }
}