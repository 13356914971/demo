package com.ljcds.demo.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;

import java.util.Map;

public class CorrectCamelCaseConverter {

    /**
     * 转换JSON字符串，正确处理null值
     */
    public static String convertToCamelCase(String jsonStr) {
        Object obj = JSON.parse(jsonStr);
        Object converted = convertObjectToCamel(obj);
        // 使用WriteMapNullValue特性，确保null值字段被序列化
        return JSON.toJSONString(converted, SerializerFeature.WriteMapNullValue);
    }

    /**
     * 递归转换对象
     */
    private static Object convertObjectToCamel(Object obj) {
        if (obj == null) {
            return null;
        }

        if (obj instanceof JSONObject) {
            JSONObject jsonObj = (JSONObject) obj;
            JSONObject result = new JSONObject();

            // 使用keySet()而不是entrySet()，这样可以获取到值为null的键
            for (String key : jsonObj.keySet()) {
                Object value = jsonObj.get(key);
                String camelKey = intelligentToCamelCase(key);
                result.put(camelKey, convertObjectToCamel(value));
            }
            return result;

        } else if (obj instanceof JSONArray) {
            JSONArray jsonArray = (JSONArray) obj;
            JSONArray result = new JSONArray();

            for (Object item : jsonArray) {
                result.add(convertObjectToCamel(item));
            }
            return result;

        } else {
            return obj;
        }
    }

    /**
     * 智能转换字段名
     */
    private static String intelligentToCamelCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        // 已经是驼峰格式的字段直接返回
        if (isAlreadyCamelCase(str)) {
            return str;
        }

        // 转换为小写并分割
        String[] parts = str.toLowerCase().split("_");
        StringBuilder result = new StringBuilder(parts[0]);

        for (int i = 1; i < parts.length; i++) {
            String part = parts[i];
            if (!part.isEmpty()) {
                result.append(Character.toUpperCase(part.charAt(0)))
                        .append(part.substring(1));
            }
        }

        return result.toString();
    }

    /**
     * 判断是否是驼峰格式
     */
    private static boolean isAlreadyCamelCase(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }

        // 全小写字母（如 "code", "data", "day"）
        if (str.matches("^[a-z]+$")) {
            return true;
        }

        // 标准驼峰格式：以小写字母开头，包含大写字母
        if (str.matches("^[a-z]+([A-Z][a-z]*)*$")) {
            return true;
        }

        return false;
    }
}