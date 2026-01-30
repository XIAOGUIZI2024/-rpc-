package com.dadaGui.rpc.proxy;

import cn.hutool.core.collection.CollUtil;
import com.dadaGui.rpc.RpcApplication;
import com.dadaGui.rpc.config.RegistryConfig;
import com.dadaGui.rpc.config.RpcConfig;
import com.dadaGui.rpc.constant.RpcConstant;
import com.dadaGui.rpc.exception.RpcErrorCode;
import com.dadaGui.rpc.exception.RpcException;
import com.dadaGui.rpc.fault.retry.RetryStrategy;
import com.dadaGui.rpc.fault.retry.RetryStrategyFactory;
import com.dadaGui.rpc.fault.tolerant.TolerantStrategy;
import com.dadaGui.rpc.fault.tolerant.TolerantStrategyFactory;
import com.dadaGui.rpc.loadbalancer.LoadBalancer;
import com.dadaGui.rpc.loadbalancer.LoadBalancerFactory;
import com.dadaGui.rpc.model.RpcRequest;
import com.dadaGui.rpc.model.RpcResponse;
import com.dadaGui.rpc.model.ServiceMetaInfo;

import com.dadaGui.rpc.registry.Registry;
import com.dadaGui.rpc.registry.RegistryFactory;

import com.dadaGui.rpc.server.tcp.VertxTcpClient;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 服务代理（JDK 动态代理）
 *
 */
public class ServiceProxy implements InvocationHandler {

    /**
     * 调用代理
     *
     * @return
     * @throws Throwable
     */
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        // 构造请求
        RpcRequest rpcRequest = RpcRequest.builder()
                // 1.获取代理方法的类的完整限定名
                .serviceName(method.getDeclaringClass().getName())
                // 2.获取代理方法的名称
                .methodName(method.getName())
                // 3.获取代理方法参数的类型
                .parameterTypes(method.getParameterTypes())
                .args(args)
                .build();
        // 从注册中心获取服务提供者请求地址
        // 1.获取rcp框架的总配置类 RpcConfig
        RpcConfig rpcConfig = RpcApplication.getRpcConfig();
        // 2.在总配置类 RpcConfig 中 获取有关注册中心的配置类 RegistryConfig
        RegistryConfig registryConfig = rpcConfig.getRegistryConfig();
        // 3.获取实现注册中心配置的组件（目前实现是用etcd中间件实现的）
        Registry registry = RegistryFactory.getInstance(registryConfig.getRegistry());
        // 4.获取注册中心中被注册服务的信息
        ServiceMetaInfo serviceMetaInfo = new ServiceMetaInfo();
        serviceMetaInfo.setServiceName(method.getDeclaringClass().getName());
        serviceMetaInfo.setServiceVersion(RpcConstant.DEFAULT_SERVICE_VERSION);
        List<ServiceMetaInfo> serviceMetaInfoList = registry.serviceDiscovery(serviceMetaInfo.getServiceKey());
        if (CollUtil.isEmpty(serviceMetaInfoList)) {
            throw new RpcException(RpcErrorCode.SERVICE_NOT_FOUND);
        }
        // 负载均衡代码
        LoadBalancer loadBalancer = LoadBalancerFactory.getInstance(rpcConfig.getLoadBalancer());
        // 将调用方法名（请求路径）作为负载均衡参数
        Map<String, Object> requestParams = new HashMap<>();
        requestParams.put("methodName", rpcRequest.getMethodName());
        ServiceMetaInfo selectedServiceMetaInfo = loadBalancer.select(requestParams, serviceMetaInfoList);
        // 调用自己定义的rpc协议来发送请求
        // 使用重试机制
        RpcResponse rpcResponse;
        try {
            RetryStrategy retryStrategy = RetryStrategyFactory.getInstance(rpcConfig.getRetryStrategy());
            rpcResponse = retryStrategy.doRetry(() ->
                    VertxTcpClient.doRequest(rpcRequest, selectedServiceMetaInfo)
            );
        } catch (Exception e) {
            TolerantStrategy tolerantStrategy = TolerantStrategyFactory.getInstance(rpcConfig.getTolerantStrategy());
            rpcResponse = tolerantStrategy.doTolerant(null, e);
        }
        return rpcResponse.getData();
    }
}
