package com.mylikesystem.mylikesystem.controller;





import com.mylikesystem.mylikesystem.common.BaseResponse;
import com.mylikesystem.mylikesystem.common.ResultUtils;
import com.mylikesystem.mylikesystem.constant.UserConstant;
import com.mylikesystem.mylikesystem.model.entity.User;
import com.mylikesystem.mylikesystem.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/user")
public class UserController {

    @Resource   // @Resource 这个注解的作用是什么？？？和 @Autowired 有什么不同
    private UserService userService;

    @GetMapping("/login")
    public BaseResponse<User> login(long userId, HttpServletRequest request){
            User user = userService.getById(userId);
            request.getSession().setAttribute(UserConstant.LOGIN_USER,user);  // 在 session 中存储了用户信息
            return ResultUtils.success(user);
    }

    @GetMapping("/get/login")
    public BaseResponse<User> currentLoginUser(HttpServletRequest request){
       User user =  userService.currentLoginUser(request);
       return ResultUtils.success(user);
    }
}
