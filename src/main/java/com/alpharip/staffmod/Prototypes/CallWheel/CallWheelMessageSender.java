package com.alpharip.staffmod.Prototypes.CallWheel;

/** Boundary for delivering a selected callout to a communication system. */
public interface CallWheelMessageSender {
    CallWheelDeliveryResult send(CallWheelAction action);
}