package com.mylikesystem.mylikesystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mylikesystem.mylikesystem.constant.UserConstant;
import com.mylikesystem.mylikesystem.model.entity.User;
import com.mylikesystem.mylikesystem.service.UserService;
import com.mylikesystem.mylikesystem.mapper.UserMapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

/**
* @author lxd
* @description 针对表【user】的数据库操作Service实现
* @createDate 2026-12-20 16:41:32
*/
@Service
@Resource
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

    @Override
    public User currentLoginUser(HttpServletRequest request){
        return (User) request.getSession().getAttribute(UserConstant.LOGIN_USER);

    }
}




