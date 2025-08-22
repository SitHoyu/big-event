package org.example.bigevent.service.impl;

import org.example.bigevent.mapper.UserMapper;
import org.example.bigevent.pojo.User;
import org.example.bigevent.service.UserService;
import org.example.bigevent.utils.Md5Util;
import org.example.bigevent.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

//注册到容器中
@Service
public class UserServiceImpl implements UserService {
    // 注入mapper以操作数据库
    @Autowired
    private UserMapper userMapper;
    @Override
    public User findByUsername(String username){
        User u = userMapper.findByUsername(username);
        return u;
    }

    @Override
    public void register(String username, String password){
        //密码加密
        String passwordMd5 = Md5Util.getMD5String(password);
        userMapper.add(username,passwordMd5);
    }

    @Override
    public void updateUserInfo(User user){
        //user.setUpdateTime(LocalDateTime.now());
        userMapper.updateUserInfo(user);
    }

    @Override
    public void updateAvatar(String avatarUrl){
        Map<String, Object> m = ThreadLocalUtil.get();
        Integer id = (Integer)m.get("id");
        userMapper.updateAvatar(avatarUrl, id);
    }

    @Override
    public void updatePwd(String newPwd){
        Map<String, Object> m = ThreadLocalUtil.get();
        Integer id = (Integer)m.get("id");
        userMapper.updatePwd(Md5Util.getMD5String(newPwd), id);
    }
}
