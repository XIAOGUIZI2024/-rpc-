package com.dadaGui.example.provider;

import com.dadaGui.example.common.model.User;
import com.dadaGui.example.common.service.UserService;
import lombok.extern.slf4j.Slf4j;

/**
 * 用户服务实现类
 *
 */
@Slf4j
public class UserServiceImpl implements UserService {

    public User getUser(User user) {
        log.info("成功调用远程函数");
        return user;
    }

    @Override
    public String getUserName(User user) {
        if (user == null){
            return "没有用户的姓名";
        }
        return "大大桂";
    }

    @Override
    public int getUserAge(User user) {
        if (user == null){
            return 0;
        }
        return user.hashCode();
    }

    @Override
    public String getUserGender(User user) {
        if (user == null){
            return "没有对像传入";
        }
        return user.getGender();
    }
}
