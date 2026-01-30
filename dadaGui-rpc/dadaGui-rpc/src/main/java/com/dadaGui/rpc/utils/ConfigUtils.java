package com.dadaGui.rpc.utils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.StrUtil;
import cn.hutool.setting.dialect.Props;
import cn.hutool.setting.yaml.YamlUtil;
import com.dadaGui.rpc.exception.RpcErrorCode;
import com.dadaGui.rpc.exception.RpcException;

import java.io.InputStream;
import java.util.Optional;

/**
 * 配置工具类
 */
public class ConfigUtils {

    private static final String PROPERTIES_EXT = ".properties";
    private static final String YAML_EXT = ".yml";
    private static final String CONFIG_BASE_NAME = "application";

    /**
     * 加载配置对象
     */
    public static <T> T loadConfig(Class<T> tClass, String prefix) {
        return loadConfig(tClass, prefix, "");
    }

    /**
     * 加载配置对象，支持区分环境
     */
    public static <T> T loadConfig(Class<T> tClass, String prefix, String environment) {
        String configName = buildConfigName(environment);

        // 优先加载 properties 文件
        T propertiesConfig = loadPropertiesConfig(tClass, prefix, configName + PROPERTIES_EXT);
        if (propertiesConfig != null) {
            return propertiesConfig;
        }

        // 其次加载 yaml 文件
        return loadYamlConfig(tClass, prefix, configName + YAML_EXT);
    }

    /**
     * 构建配置文件名
     */
    private static String buildConfigName(String environment) {
        return StrUtil.isNotBlank(environment)
                ? CONFIG_BASE_NAME + "-" + environment
                : CONFIG_BASE_NAME;
    }

    /**
     * 加载 Properties 配置
     */
    private static <T> T loadPropertiesConfig(Class<T> tClass, String prefix, String fileName) {
        try (InputStream is = ConfigUtils.class.getClassLoader().getResourceAsStream(fileName)) {
            if (is != null) {
                Props props = new Props(fileName);
                return props.toBean(tClass, prefix);
            }
        } catch (Exception e) {
            // 记录日志或静默处理，保持与原有逻辑一致
        }
        return null;
    }

    /**
     * 加载 YAML 配置
     */
    private static <T> T loadYamlConfig(Class<T> tClass, String prefix, String fileName) {
        try (InputStream is = ConfigUtils.class.getClassLoader().getResourceAsStream(fileName)) {
            if (is != null) {
                Dict dict = YamlUtil.load(is, Dict.class);
                return Optional.ofNullable(dict.getBean(prefix))
                        .map(source -> BeanUtil.copyProperties(source, tClass))
                        .orElse(null);
            }
        } catch (Exception e) {
            throw new RpcException(RpcErrorCode.CONFIG_ERROR);
        }
        return null;
    }
}