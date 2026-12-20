package com.mylikesystem.mylikesystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mylikesystem.mylikesystem.model.entity.Blog;
import com.mylikesystem.mylikesystem.service.BlogService;
import com.mylikesystem.mylikesystem.mapper.BlogMapper;
import org.springframework.stereotype.Service;

/**
* @author lxd
* @description 针对表【blog】的数据库操作Service实现
* @createDate 2026-12-20 16:41:32
*/
@Service
public class BlogServiceImpl extends ServiceImpl<BlogMapper, Blog>
    implements BlogService{

}




