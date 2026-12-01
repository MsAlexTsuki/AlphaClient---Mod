// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.cosmetics;

import net.minecraft.launchwrapper.IClassTransformer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/**
 * Applies local emote poses through AlphaClient's existing Forge CoreMod.
 * This replaces the production Mixin bootstrap and keeps the client CoreMod-only.
 */
public final class EmoteModelTransformer implements IClassTransformer {
    private static final String MODEL_BIPED = "net.minecraft.client.model.ModelBiped";
    private static final String HOOK_OWNER =
            "com/alpharip/staffmod/cosmetics/EmoteRenderHooks";
    private static volatile boolean installed;
    private static volatile boolean missingReported;

    @Override
    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null || !MODEL_BIPED.equals(transformedName)) {
            return basicClass;
        }

        try {
            ClassNode classNode = new ClassNode();
            new ClassReader(basicClass).accept(classNode, 0);

            boolean changed = false;
            for (MethodNode method : classNode.methods) {
                if (!isRotationMethod(method)) {
                    continue;
                }

                for (AbstractInsnNode instruction : method.instructions.toArray()) {
                    if (instruction.getOpcode() != Opcodes.RETURN) {
                        continue;
                    }

                    InsnList hook = new InsnList();
                    hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                    hook.add(new VarInsnNode(Opcodes.ALOAD, 7));
                    hook.add(new MethodInsnNode(
                            Opcodes.INVOKESTATIC,
                            HOOK_OWNER,
                            "applyEmotePose",
                            "(Ljava/lang/Object;Ljava/lang/Object;)V",
                            false
                    ));
                    method.instructions.insertBefore(instruction, hook);
                    changed = true;
                }

                if (changed) {
                    break;
                }
            }

            if (!changed) {
                if (!missingReported) {
                    missingReported = true;
                    System.err.println("[AlphaClient] Could not find ModelBiped.setRotationAngles; emote poses remain unavailable.");
                }
                return basicClass;
            }

            ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS);
            classNode.accept(writer);
            installed = true;
            System.out.println("[AlphaClient] Installed the CoreMod emote pose hook.");
            return writer.toByteArray();
        } catch (Throwable error) {
            System.err.println("[AlphaClient] Emote model transformer failed; vanilla player rendering was left unchanged.");
            error.printStackTrace();
            return basicClass;
        }
    }

    public static boolean isInstalled() {
        return installed;
    }

    private static boolean isRotationMethod(MethodNode method) {
        boolean expectedName = "setRotationAngles".equals(method.name)
                || "func_78087_a".equals(method.name)
                || "a".equals(method.name);
        return expectedName
                && method.desc.startsWith("(FFFFFFL")
                && method.desc.endsWith(";)V");
    }
}
