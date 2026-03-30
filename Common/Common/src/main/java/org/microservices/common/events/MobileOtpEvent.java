package org.microservices.common.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MobileOtpEvent {
    private String phoneNumber;
    private String otp;

}
