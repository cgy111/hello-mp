package com.cgy.hellomp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cgy.hellomp.entity.User;
import com.cgy.hellomp.mapper.UserMapper;
import com.cgy.hellomp.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UseServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
}
