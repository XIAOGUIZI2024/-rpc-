package com.dadaGui.example.consumer;

import com.dadaGui.example.common.model.User;
import com.dadaGui.example.common.service.UserService;
import com.dadaGui.rpc.RpcApplication;
import com.dadaGui.rpc.proxy.ServiceProxyFactory;

/**
 * 简易服务消费者示例
 *
 * @author <a href="https://github.com/liyupi">程序员鱼皮</a>
 * @learn <a href="https://codefather.cn">编程宝典</a>
 * @from <a href="https://yupi.icu">编程导航知识星球</a>
 */
public class EasyConsumerExample {

    public static void main(String[] args) {

        RpcApplication.init();

//        System.out.println("年龄: "+userService.getUserAge(user));
//        System.out.println("性别: "+userService.getUserGender(user));
    }
}
