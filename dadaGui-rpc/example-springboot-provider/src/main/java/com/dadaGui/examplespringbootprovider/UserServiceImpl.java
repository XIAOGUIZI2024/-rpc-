package com.dadaGui.examplespringbootprovider;

import com.dadaGui.example.common.model.User;
import com.dadaGui.example.common.service.UserService;

import com.dadaGui.rpc.springboot.springboot.starter.annotation.RpcService;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 *

 */
@Service
@RpcService
public class UserServiceImpl implements UserService {

    public User getUser(User user) {
        System.out.println("用户名：" + user.getName());
        return user;
    }

    @Override
    public String getUserName(User user) {
        return null;
    }

    @Override
    public int getUserAge(User user) {
        return 0;
    }

    @Override
    public String getUserGender(User user) {
        return null;
    }
}
