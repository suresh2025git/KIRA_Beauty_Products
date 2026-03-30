package com.kira.notification.controller;

import com.kira.notification.dto.EmailRequest;
import com.kira.notification.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notifications")
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/send-otp")
    public ResponseEntity<String> sentOtp(@RequestBody EmailRequest emailRequest) {

        emailService.sendEmail(
                emailRequest.getSendTo(),
                emailRequest.getName(),
                emailRequest.getOtp()
        );
        return ResponseEntity.ok("OTP sent to email");
    }

//    @PostMapping("/email")
//    public ResponseEntity<String> sendGenericEmail(
//            @RequestBody GenericEmailRequest request) {
//
//        emailService.sendGenericEmail(
//                request.getEventType(),
//                request.getEmail(),
//                request.getData()
//        );
//
//        return ResponseEntity.ok("Email sent successfully");
//    }

    @GetMapping("/")
    public String check(){
        return "ok";
    }
}