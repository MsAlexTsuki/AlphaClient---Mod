package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

public final class UpdatePolicy {
    private final boolean allowBetaChannel;
    public UpdatePolicy(boolean allowBetaChannel) { this.allowBetaChannel = allowBetaChannel; }
    public boolean isChannelAllowed(UpdateChannel channel) {
        return channel == UpdateChannel.STABLE || (channel == UpdateChannel.BETA && allowBetaChannel);
    }
}
