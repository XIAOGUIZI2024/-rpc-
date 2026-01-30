package com.dadaGui.rpc;

import com.dadaGui.rpc.config.RegistryConfig;
import com.dadaGui.rpc.config.RpcConfig;
import com.dadaGui.rpc.constant.RpcConstant;
import com.dadaGui.rpc.registry.Registry;
import com.dadaGui.rpc.registry.RegistryFactory;
import com.dadaGui.rpc.utils.ConfigUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * RPC 框架应用
 * 相当于 holder，存放了项目全局用到的变量。双检锁单例模式实现
 */
@Slf4j
public class RpcApplication {

    private static volatile RpcConfig rpcConfig;

    /**
     * 框架初始化，支持传入自定义配置
     *
     * @param newRpcConfig
     */
    public static void init(RpcConfig newRpcConfig) {
        rpcConfig = newRpcConfig;
        log.info("rpc init, config = {}", newRpcConfig.toString());
        // 注册中心初始化
        // todo 这个要进行判断如果是服务提供者，就进行注册中心的初始化
        RegistryConfig registryConfig = rpcConfig.getRegistryConfig();
        Registry registry = RegistryFactory.getInstance(registryConfig.getRegistry());
        registry.init(registryConfig);
        log.info("registry init,config = {}",registryConfig);
        //创建并注册 ShutdownHook ,JVM识别另外开一个线程退出
        Runtime.getRuntime().addShutdownHook(new Thread(registry::destroy));
    }

    /**
     * 初始化
     */
    public static void init() {
        RpcConfig newRpcConfig;
        try {
            // 读取rpc框架基础配置文件
            newRpcConfig = ConfigUtils.loadConfig(RpcConfig.class, RpcConstant.DEFAULT_CONFIG_PREFIX);
            // 读取注册中心的配置文件
            RegistryConfig registryConfig = ConfigUtils.loadConfig(RegistryConfig.class, RpcConstant.DEFAULT_Registry_CONFIG_PREFIX);
            newRpcConfig.setRegistryConfig(registryConfig);
        } catch (Exception e) {
            // 配置加载失败，使用默认值
            newRpcConfig = new RpcConfig();
        }
        init(newRpcConfig);
    }

    /**
     * 获取配置
     *
     * @return
     */
    public static RpcConfig getRpcConfig() {
        if (rpcConfig == null) {
            synchronized (RpcApplication.class) {
                if (rpcConfig == null) {
                    init();
                }
            }
        }
        return rpcConfig;
    }
}
