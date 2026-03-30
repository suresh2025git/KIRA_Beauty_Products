package org.microservices.common.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VendorRegisterEvent {
    private UUID userId;
    private String email;
    private String businessName;
    private String phone;
    private String gstNumber;
    private String businessLicense;

}
