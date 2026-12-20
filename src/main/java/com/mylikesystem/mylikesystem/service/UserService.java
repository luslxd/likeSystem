package com.mylikesystem.mylikesystem.service;

import com.mylikesystem.mylikesystem.model.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletRequest;

/**
* @author lxd
* @description 针对表【user】的数据库操作Service
* @createDate 2026-12-20 16:41:32
*/
public interface UserService extends IService<User> {

    User currentLoginUser(HttpServletRequest request);
}
