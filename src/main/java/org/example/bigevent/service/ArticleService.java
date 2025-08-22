package org.example.bigevent.service;

import jakarta.validation.constraints.NotNull;
import org.example.bigevent.pojo.Article;
import org.example.bigevent.pojo.PageBean;

public interface ArticleService {
    // 添加文章
    void add(Article article);

    // 获取文章列表(条件分页)
    PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state);

    // 根据id查询文章
    Article findById(@NotNull Integer id);

    // 删除文章
    void delete(@NotNull Integer id);

    // 更新文章
    void update(Article article);
}
