package com.dadaGui.example.common.service;

import com.dadaGui.example.common.model.User;

/**
 * 用户服务
 *
 */
public interface UserService {

    /**
     * 获取用户
     *
     * @param user
     * @return
     */
    User getUser(User user);

    /**
     * 用于测试 mock 接口返回值
     *
     * @return
     */
    default short getNumber() {
        return 1;
    }

    /**
     * 获取用户的姓名
     * @param user
     * @return
     */
    String getUserName(User user);

    /**
     * 获取用户的年龄
     * @param user
     * @return
     */
    int getUserAge(User user);

    /**
     * 获取用户的性别
     * @param user
     * @return
     */
    String getUserGender(User user);


}
