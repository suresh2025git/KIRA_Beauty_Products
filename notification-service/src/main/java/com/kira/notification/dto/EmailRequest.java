package com.kira.notification.dto;

import lombok.Data;

@Data
public class EmailRequest {

    private String sendTo;
    private String name;
    private String otp;
    private String phoneNumber;
}
