package com.kahakry.flame.common.utils;

import cn.hutool.core.lang.Validator;

/**
 * 验证器工具
 *
 * @author kahakry
 * @date 2026-01-21 23:21:32
 */
public class ValidatorUtils extends Validator {

    public static boolean isPort(String portStr) {
        int port;
        try {
            port = Integer.parseInt(portStr);
        } catch (NumberFormatException e) {
            return false;
        }

        return port >= 0 && port <= 65535;
    }

    private ValidatorUtils() {}
}
