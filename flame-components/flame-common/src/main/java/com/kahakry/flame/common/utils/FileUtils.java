package com.kahakry.flame.common.utils;

import com.kahakry.flame.common.exception.SystemException;

import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import cn.hutool.core.util.StrUtil;

/**
 * 文件工具类
 *
 * @author kahakry
 * @date 2026-01-21 23:21:32
 */
public class FileUtils {

    private static final String FILE_NOT_FOUND_TEXT = "文件不存在：";

    public static String getPath(String relativeFilePath) {
        try {
            URL fileUrl = FileUtils.class.getClassLoader().getResource(relativeFilePath);
            if (Objects.isNull(fileUrl)) {
                throw new SystemException(FILE_NOT_FOUND_TEXT + relativeFilePath);
            } else {
                String filePath = fileUrl.getPath();
                if (filePath.startsWith("/") && filePath.contains(":")) {
                    filePath = filePath.substring(1);
                }

                return filePath;
            }
        } catch (Exception e) {
            throw new SystemException("获取文件路径失败", e);
        }
    }

    public static String getInstalledPath(Class<?> clazz) {
        String installedPath = clazz.getProtectionDomain().getCodeSource().getLocation().getPath();
        if (installedPath.startsWith("/") && installedPath.contains(":")) {
            installedPath = installedPath.substring(1);
        }
        return installedPath;
    }

    public static String getContent(String relativeFilePath) {
        try {
            URL fileUrl = FileUtils.class.getClassLoader().getResource(relativeFilePath);
            if (Objects.isNull(fileUrl)) {
                throw new SystemException(FILE_NOT_FOUND_TEXT + relativeFilePath);
            } else {
                byte[] fileBytes = Files.readAllBytes(Paths.get(fileUrl.toURI()));
                return new String(fileBytes, StandardCharsets.UTF_8);
            }
        } catch (Exception e) {
            throw new SystemException("获取文件内容失败", e);
        }
    }

    public static List<String> getLines(String relativeFilePath) {
        Stream<String> linesStream = null;

        List<String> resultList;
        try {
            URL fileUrl = FileUtils.class.getClassLoader().getResource(relativeFilePath);
            if (Objects.isNull(fileUrl)) {
                throw new SystemException(FILE_NOT_FOUND_TEXT + relativeFilePath);
            }

            linesStream = Files.lines(Paths.get(fileUrl.toURI()));
            resultList = linesStream.filter(StrUtil::isNotBlank).collect(Collectors.toList());
        } catch (Exception e) {
            throw new SystemException("获取文件内容失败", e);
        } finally {
            ResourceUtils.closeResource(linesStream);
        }

        return resultList;
    }

    public static String getExternalPath(String relativeFilePath) {
        try {
            URL fileUrl = FileUtils.class.getClassLoader().getResource(relativeFilePath);
            if (Objects.isNull(fileUrl)) {
                throw new SystemException(FILE_NOT_FOUND_TEXT + relativeFilePath);
            } else {
                return fileUrl.toExternalForm();
            }
        } catch (Exception e) {
            throw new SystemException("获取文件路径失败", e);
        }
    }

    private FileUtils() {}
}
