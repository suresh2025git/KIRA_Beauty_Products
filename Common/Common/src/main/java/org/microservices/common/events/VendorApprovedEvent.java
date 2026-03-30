package org.microservices.common.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

// Example in org.microservices.common.events
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VendorApprovedEvent {
    private UUID vendorId;
    private String businessName;
    private String email;
}
