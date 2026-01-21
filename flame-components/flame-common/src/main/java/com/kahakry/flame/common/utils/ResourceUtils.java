package com.kahakry.flame.common.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

/**
 * 资源工具类
 *
 * @author kahakry
 * @date 2026-01-21 23:21:32
 */
public class ResourceUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(ResourceUtils.class);

    public static <T extends AutoCloseable> void closeResource(T obj) {
        try {
            if (Objects.nonNull(obj)) {
                obj.close();
            }
        } catch (Exception ex) {
            LOGGER.error("关闭资源失败", ex);
        }
    }

    private ResourceUtils() {
    }
}