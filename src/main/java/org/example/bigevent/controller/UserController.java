package org.example.bigevent.controller;

import com.auth0.jwt.JWT;
import jakarta.validation.constraints.Pattern;
import org.example.bigevent.pojo.Result;
import org.example.bigevent.pojo.User;
import org.example.bigevent.service.UserService;
import org.example.bigevent.utils.JwtUtil;
import org.example.bigevent.utils.Md5Util;
import org.example.bigevent.utils.ThreadLocalUtil;
import org.hibernate.validator.constraints.URL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    //controller用来处理请求,与前端交互
    @Autowired
    private UserService userService;
    @PostMapping("/register")
    public Result register(@Pattern(regexp = "^\\S{5,16}$") String username, @Pattern(regexp = "^\\S{5,16}$") String password){
        //用户名和密码合理性校验(前后端都要有)
//        if(username == null || username.length() < 3 || password.length() < 3){
//            return Result.parameterFail("参数不合法");
//        }
        //查询用户
        User u = userService.findByUsername(username);
        if(u == null){
            //没有重复用户名
            userService.register(username,password);
        }else{
            return Result.fail("用户名重复");
        }
        //添加用户

        return Result.success();
    }

    //泛型是字符串,因为要返回令牌
    @PostMapping("/login")
    public Result<String> login(@Pattern(regexp = "^\\S{5,16}$") final String username, @Pattern(regexp = "^\\S{5,16}$") final String password){
        //根据用户名查询用户
        User loginUser = userService.findByUsername(username);
        if(loginUser == null){
            return Result.parameterFail("用户名不存在");
        }

        //判断密码是否正确(数据库中的密码是加密的)
        String passwordMd5 = Md5Util.getMD5String(password);
        if(!loginUser.getPassword().equals(passwordMd5)){
            return Result.parameterFail("密码错误");
        }else{
            //登陆成功
            //生成token
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", loginUser.getId());
            claims.put("username", loginUser.getUsername());
            String token = JwtUtil.genToken(claims);
            return Result.success(token);
        }
    }

    @GetMapping("/userinfo")
    public Result<User> getUserInfo(@RequestHeader(name="Authorization") String token){
        Map<String, Object> m = ThreadLocalUtil.get();
        String username = (String) m.get("username");
        User user = userService.findByUsername(username);
    	return Result.success(user);
    }

    @PutMapping("/update")
    public Result updateUserInfo(@RequestBody @Validated User user){
        userService.updateUserInfo(user);
        return Result.success();
    }

    @PatchMapping("/updateAvatar")
    //@RequestParam接受的数据来自请求头
    public Result updateAvatar(@RequestParam @URL String avatarUrl){
        userService.updateAvatar(avatarUrl);
        return Result.success();
    }

    @PatchMapping("/updatePwd")
    //@RequestBody接受数据来自请求体
    public Result updatePassword(@RequestBody Map<String, String> params){
        //校验参数
        String oldPwd = params.get("old_pwd"); //旧密码
        String newPwd = params.get("new_pwd"); //新密码
        String rePwd = params.get("re_pwd"); //确认密码
        if(!StringUtils.hasLength(oldPwd) || !StringUtils.hasLength(newPwd) || !StringUtils.hasLength(rePwd)){
            return Result.parameterFail("参数不合法");
        }
        Map<String, Object> map= ThreadLocalUtil.get();
        String username = (String) map.get("username");
        User user = userService.findByUsername(username);
        if(!rePwd.equals(newPwd)){
            return Result.fail("两次密码不一致");
        }
        if(!user.getPassword().equals(Md5Util.getMD5String(oldPwd))){
            return Result.fail("旧密码错误");
        }

        userService.updatePwd(newPwd);
        return Result.success();
    }
}
