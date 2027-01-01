package com.alpharip.staffmod.Prototypes.CallWheel;

import com.alpharip.staffmod.Prototypes.AlphaCommunicationCore.CommunicationChannel;
import com.alpharip.staffmod.Prototypes.AlphaCommunicationCore.CommunicationIdentity;
import com.alpharip.staffmod.Prototypes.AlphaCommunicationCore.CommunicationMessagePriority;
import com.alpharip.staffmod.Prototypes.AlphaCommunicationCore.CommunicationMessageType;
import com.alpharip.staffmod.Prototypes.AlphaCommunicationCore.CommunicationService;
import com.alpharip.staffmod.Prototypes.AlphaCommunicationCore.CommunicationTransportResult;

/** Adapts callout delivery to the existing AlphaCommunicationCore service. */
public final class CallWheelCommunicationAdapter implements CallWheelMessageSender {
    private final CommunicationService communication;
    private final CommunicationIdentity sender;
    public CallWheelCommunicationAdapter(CommunicationService communication, CommunicationIdentity sender) {
        if (communication == null || sender == null) throw new IllegalArgumentException("Communication service and identity required");
        this.communication = communication; this.sender = sender;
    }
    public CallWheelDeliveryResult send(CallWheelAction action) {
        if (action == null) return new CallWheelDeliveryResult(false, "Action is required.", null);
        CommunicationTransportResult result = communication.send(sender, CommunicationChannel.GENERAL,
                CommunicationMessageType.MESSAGE, CommunicationMessagePriority.NORMAL, action.getMessage());
        return new CallWheelDeliveryResult(result != null && result.isAccepted(),
                result == null ? "Communication service returned no result." : result.getMessage(), action);
    }
}