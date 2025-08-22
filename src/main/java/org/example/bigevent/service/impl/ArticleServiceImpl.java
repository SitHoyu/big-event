package org.example.bigevent.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.bigevent.mapper.ArticleMapper;
import org.example.bigevent.pojo.Article;
import org.example.bigevent.pojo.PageBean;
import org.example.bigevent.service.ArticleService;
import org.example.bigevent.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ArticleServiceImpl implements ArticleService {
    @Autowired
    private ArticleMapper articleMapper;
    @Override
    public void add(Article article){
        Map<String, Object> m = ThreadLocalUtil.get();
        int userId = (Integer) m.get("id");
        article.setCreateUser(userId);
        articleMapper.add(article);
    }

    @Override
    public PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state){
        PageBean<Article> pb = new PageBean<>();
        //分页查询,会自动拼接到sql语句中
        PageHelper.startPage(pageNum, pageSize);
        Map<String, Object> m = ThreadLocalUtil.get();
        int userId = (Integer) m.get("id");
        List<Article> as = articleMapper.list(userId, categoryId, state);
        //将数据填充到PageBean中
        //Page是List的实现类,这里向下强转才能调用子类中的特有方法
        Page<Article> p = (Page<Article>) as;
        pb.setTotal(p.getTotal()); //条目数量
        pb.setItems(p.getResult()); //条目
        return pb;
    }

    @Override
    public void update(Article article){
        articleMapper.update(article);
    }

    @Override
    public Article findById(Integer id){
        return articleMapper.findById(id);
    }

    @Override
    public void delete(Integer id){
        articleMapper.delete(id);
    }
}
