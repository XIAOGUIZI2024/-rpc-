package com.dadaGui.rpc.test;

import com.dadaGui.rpc.config.RegistryConfig;
import com.dadaGui.rpc.model.ServiceMetaInfo;
import com.dadaGui.rpc.registry.EtcdRegistry;
import com.dadaGui.rpc.registry.Registry;

import java.util.List;

import static com.dadaGui.rpc.constant.RpcConstant.DEFAULT_SERVICE_VERSION;

/**
 * @InterfaceName: RegistryTest
 * @Description:
 * @Author: YourName
 * @Date: 2026/1/28
 */
public class RegistryTest {
    final static Registry registry = new EtcdRegistry();
    public static void main(String[] args) throws Exception{
        // 初始化注册中心
        RegistryConfig registryConfig = new RegistryConfig();
        registryConfig.setAddress("http://localhost:2379");
        registry.init(registryConfig);
        registerTest();
        serviceDiscoveryTest();
        unRegisterTest();
    }

    public static void registerTest() throws Exception{
        // 模拟注册服务在注册中心上
        // 注册A个服务
        ServiceMetaInfo serviceMetaInfoA = new ServiceMetaInfo();
        serviceMetaInfoA.setServiceName("Service");
        serviceMetaInfoA.setServiceVersion(DEFAULT_SERVICE_VERSION);
        serviceMetaInfoA.setServiceHost("localhost");
        serviceMetaInfoA.setServicePort(8081);
        registry.register(serviceMetaInfoA);
        // 注册服务B
        ServiceMetaInfo serviceMetaInfoB = new ServiceMetaInfo();
        serviceMetaInfoB.setServiceName("Service");
        serviceMetaInfoB.setServiceVersion(DEFAULT_SERVICE_VERSION);
        serviceMetaInfoB.setServiceHost("localhost");
        serviceMetaInfoB.setServicePort(8082);
        registry.register(serviceMetaInfoB);
        // 注册服务C
        ServiceMetaInfo serviceMetaInfoC = new ServiceMetaInfo();
        serviceMetaInfoC.setServiceName("Service");
        serviceMetaInfoC.setServiceVersion(DEFAULT_SERVICE_VERSION);
        serviceMetaInfoC.setServiceHost("localhost");
        serviceMetaInfoC.setServicePort(8083);
        registry.register(serviceMetaInfoC);
    }

    public static void serviceDiscoveryTest(){
        System.out.println();
        System.out.println("##########");
        ServiceMetaInfo serviceMetaInfoC = new ServiceMetaInfo();
        serviceMetaInfoC.setServiceName("Service");
        serviceMetaInfoC.setServiceVersion(DEFAULT_SERVICE_VERSION);
        List<ServiceMetaInfo> service = registry.serviceDiscovery(serviceMetaInfoC.getServiceKey());
        System.out.println(service.size());
        service.forEach(
                serviceMetaInfo ->{System.out.println("服务的名称: "+serviceMetaInfo.getServiceName() + "服务注册节点键名: "+serviceMetaInfo.getServiceNodeKey());}
        );
    }
    public static void unRegisterTest(){
        // 注册A个服务
        ServiceMetaInfo serviceMetaInfoA = new ServiceMetaInfo();
        serviceMetaInfoA.setServiceName("Service A");
        serviceMetaInfoA.setServiceVersion(DEFAULT_SERVICE_VERSION);
        serviceMetaInfoA.setServiceHost("localhost");
        serviceMetaInfoA.setServicePort(8081);
        registry.unRegister(serviceMetaInfoA);
    }
}
