package com.alpharip.staffmod.Prototypes.AntiPhishingWarningForFakeVerificationMessages;

/** Adapter boundary for a future Minecraft chat/HUD warning. */
public interface PhishingWarningPresenter {
    PhishingWarningPresenter NO_OP = new PhishingWarningPresenter() {
        public void show(PhishingWarning warning, String displayText) { }
    };

    void show(PhishingWarning warning, String displayText);
}
