package com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.queue;

import com.alpharip.staffmod.Prototypes.AlphaSocialNetworkClient.model.SocialRequest;

public final class SocialRequestValidator {
    public static final int MAX_OPERATION_LENGTH = 100;
    public static final int MAX_PAYLOAD_LENGTH = 16384;

    public String validate(String serviceId, String operation, String payload) {
        if (serviceId == null || serviceId.trim().isEmpty()) return "Service ID is required.";
        if (operation == null || operation.trim().isEmpty()) return "Operation is required.";
        if (operation.length() > MAX_OPERATION_LENGTH) return "Operation is too long.";
        if (payload != null && payload.length() > MAX_PAYLOAD_LENGTH) return "Payload exceeds the local limit.";
        return null;
    }

    public String validate(SocialRequest request) {
        if (request == null) return "Request is required.";
        return validate(request.getServiceId(), request.getOperation(), request.getPayload());
    }
}
