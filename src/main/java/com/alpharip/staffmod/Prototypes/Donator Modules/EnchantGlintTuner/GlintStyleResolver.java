package com.alpharip.staffmod.prototypes.enchantglinttuner;

public final class GlintStyleResolver {
    public GlintRenderStyle resolve(GlintTunerConfig config, GlintRenderContext context) {
        if (!GlintSettingsValidator.isValid(config) || context == null)
            return new GlintRenderStyle(false, 0, 1.0F, GlintAnimation.STATIC);
        GlintColor base = config.isUseCustomColor() || config.getPreset() == GlintPreset.CUSTOM
                ? config.getCustomColor() : GlintPresetCatalog.colorFor(config.getPreset());
        GlintColor adjusted = GlintColorMath.multiply(base, config.getIntensity());
        float alpha = config.getIntensity() <= 0.0F ? 0.0F : Math.min(1.0F, 0.55F + config.getIntensity() * 0.2F);
        if (config.getAnimation() == GlintAnimation.PULSE) {
            double phase = (context.getTimeMillis() % 1600L) / 1600.0D * Math.PI * 2.0D;
            alpha *= (float) (0.65D + 0.35D * (0.5D + 0.5D * Math.sin(phase)));
        }
        return new GlintRenderStyle(config.isEnabled(), GlintColorMath.toArgb(adjusted, alpha),
                config.getSpeed(), config.getAnimation());
    }
}
