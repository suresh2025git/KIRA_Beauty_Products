package com.kira.notification.dto;

import lombok.Data;

import java.util.Map;

@Data
public class GenericEmailRequest {

    private String eventType;
    private String email;
    private Map<String, Object> data;

}