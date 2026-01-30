package com.dadaGui.example.consumer;

import com.dadaGui.example.common.model.User;
import com.dadaGui.example.common.service.UserService;
import com.dadaGui.rpc.bootstrap.ConsumerBootstrap;
import com.dadaGui.rpc.proxy.ServiceProxyFactory;

/**
 * 简易服务消费者示例
 */
public class ConsumerExample {

    public static void main(String[] args) {
        UserService userService = ServiceProxyFactory.getProxy(UserService.class);
        User user = new User();
        user.setName("dadaGui");

        System.out.println("性名: "+userService.getUserName(user));
    }
}
