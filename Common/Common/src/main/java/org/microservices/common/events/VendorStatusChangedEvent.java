package org.microservices.common.events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VendorStatusChangedEvent {

    private UUID vendorId;
    private UUID userId;
    private String businessName;
    private String email;
    private String newStatus;
    private String oldStatus;
}