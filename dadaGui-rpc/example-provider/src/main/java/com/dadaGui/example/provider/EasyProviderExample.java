package com.dadaGui.example.provider;



import com.dadaGui.example.common.service.UserService;
import com.dadaGui.rpc.RpcApplication;
import com.dadaGui.rpc.config.RegistryConfig;
import com.dadaGui.rpc.config.RpcConfig;
import com.dadaGui.rpc.model.ServiceMetaInfo;
import com.dadaGui.rpc.registry.LocalRegistry;
import com.dadaGui.rpc.registry.Registry;
import com.dadaGui.rpc.registry.RegistryFactory;
import com.dadaGui.rpc.server.VertxHttpServer;

/**
 * 简易服务提供者示例
 */
public class EasyProviderExample {

    public static void main(String[] args) {
        // RPC 框架初始化
        RpcApplication.init();
        // 本地注册服务
        String serviceName = UserService.class.getName();
        LocalRegistry.register(serviceName, UserServiceImpl.class);
        // etcd注册服务在注册中心暴露出去使用
        RpcConfig rpcConfig = RpcApplication.getRpcConfig();
        RegistryConfig registryConfig = rpcConfig.getRegistryConfig();
        Registry registry = RegistryFactory.getInstance(registryConfig.getRegistry());
        ServiceMetaInfo serviceMetaInfo = new ServiceMetaInfo();
        serviceMetaInfo.setServiceName(serviceName);
        serviceMetaInfo.setServiceHost(rpcConfig.getServerHost());
        serviceMetaInfo.setServicePort(rpcConfig.getServerPort());
        try {
            registry.register(serviceMetaInfo);
        } catch(Exception e) {
            throw new RuntimeException(e);
        }
        // 启动 web 服务
        VertxHttpServer vertxHttpServer = new VertxHttpServer();
        vertxHttpServer.doStart(8081);
    }
}
