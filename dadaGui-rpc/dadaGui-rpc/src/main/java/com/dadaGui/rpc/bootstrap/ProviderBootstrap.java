package com.dadaGui.rpc.bootstrap;



import com.dadaGui.rpc.RpcApplication;
import com.dadaGui.rpc.config.RegistryConfig;
import com.dadaGui.rpc.config.RpcConfig;
import com.dadaGui.rpc.exception.RpcErrorCode;
import com.dadaGui.rpc.exception.RpcException;
import com.dadaGui.rpc.model.ServiceMetaInfo;
import com.dadaGui.rpc.model.ServiceRegisterInfo;
import com.dadaGui.rpc.registry.LocalRegistry;
import com.dadaGui.rpc.registry.Registry;
import com.dadaGui.rpc.registry.RegistryFactory;
import com.dadaGui.rpc.server.tcp.VertxTcpServer;

import java.util.List;

/**
 * 服务提供者初始化
 */
public class ProviderBootstrap {

    /**
     * 初始化
     */
    public static void init(List<ServiceRegisterInfo<?>> serviceRegisterInfoList) {
        // RPC 框架初始化（配置和注册中心）
        RpcApplication.init();
        // 全局配置
        final RpcConfig rpcConfig = RpcApplication.getRpcConfig();
        // 注册服务
        for (ServiceRegisterInfo<?> serviceRegisterInfo : serviceRegisterInfoList) {
            String serviceName = serviceRegisterInfo.getServiceName();
            // 本地注册
            LocalRegistry.register(serviceName, serviceRegisterInfo.getImplClass());
            // 注册服务到注册中心
            RegistryConfig registryConfig = rpcConfig.getRegistryConfig();
            Registry registry = RegistryFactory.getInstance(registryConfig.getRegistry());
            ServiceMetaInfo serviceMetaInfo = new ServiceMetaInfo();
            serviceMetaInfo.setServiceName(serviceName);
            serviceMetaInfo.setServiceHost(rpcConfig.getServerHost());
            serviceMetaInfo.setServicePort(rpcConfig.getServerPort());
            try {
                registry.register(serviceMetaInfo);
            } catch (Exception e) {
                throw new RpcException(RpcErrorCode.REGISTRY_ERROR);
            }
        }

        // 启动服务器
        VertxTcpServer vertxTcpServer = new VertxTcpServer();
        vertxTcpServer.doStart(rpcConfig.getServerPort());
    }
}
