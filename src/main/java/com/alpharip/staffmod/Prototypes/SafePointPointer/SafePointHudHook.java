package com.alpharip.staffmod.SafePointPointer;
import net.minecraft.client.Minecraft;
/** Integration boundary only; this class does not register itself or install a Mixin. */
public final class SafePointHudHook {
 private final SafePointPointerController controller; private final SafePointHudRenderer renderer;
 public SafePointHudHook(SafePointPointerController c,SafePointHudRenderer r){if(c==null||r==null)throw new IllegalArgumentException("hook dependencies are required");controller=c;renderer=r;}
 public void onOverlayRender(Minecraft mc){SafePointSnapshot s=controller.getSnapshot();if(s!=null)renderer.render(mc,s,controller.getConfig());}
}
