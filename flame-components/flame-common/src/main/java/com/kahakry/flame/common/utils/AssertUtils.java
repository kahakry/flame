package com.kahakry.flame.common.utils;

import com.kahakry.flame.common.exception.BusinessException;

/**
 * 断言工具类
 *
 * @author kahakry
 * @date 2026-01-21 23:21:32
 */
public class AssertUtils {

    public static void isTrue(boolean expression, String message) {
        if (!expression) {
            throw new BusinessException(message);
        }
    }
}
