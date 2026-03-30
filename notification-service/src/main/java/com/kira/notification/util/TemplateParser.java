package com.kira.notification.util;

import java.util.Map;

public class TemplateParser {

    public static String parse(String template, Map<String, Object> data) {

        String result = template;

        for (Map.Entry<String, Object> entry : data.entrySet()) {

            String key = "{{" + entry.getKey() + "}}";

            result = result.replace(key, entry.getValue().toString());
        }

        return result;
    }
}