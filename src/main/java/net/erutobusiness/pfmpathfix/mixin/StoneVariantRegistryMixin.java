package net.erutobusiness.pfmpathfix.mixin;

import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

/**
 * Excludes Decorative Paths blocks from Paladin's Furniture stone-variant detection.
 *
 * <p><b>Symptom.</b> With Decorative Paths installed, some PFM furniture (kitchen counters,
 * chairs) renders as missing-texture purple and black.
 *
 * <p><b>Cause.</b> {@code StoneVariantRegistry.getVariantFromBlock} decides what is a stone
 * material by substring-matching the block name for "diorite", "andesite", "granite" and so on.
 * Decorative Paths blocks such as {@code diorite_path_14} match by name, so PFM builds furniture
 * from them — but it cannot resolve the path blocks' textures, so the result has none.
 * (Same shape as PFM issues #215 and #262.)
 *
 * <p><b>Fix.</b> Return {@code Optional.empty()} for anything in the {@code decorativepaths}
 * namespace. Vanilla and every other mod are untouched.
 *
 * <p><b>remap = false</b>: the target is PFM's own method, not a Minecraft one.
 * If PFM is absent the mixin has no target and is skipped.
 */
@Mixin(targets = "com.unlikepaladin.pfm.data.materials.StoneVariantRegistry", remap = false)
public class StoneVariantRegistryMixin {

    @Inject(method = "getVariantFromBlock", at = @At("HEAD"), cancellable = true, remap = false)
    private void pfmpathfix$excludeDecorativePaths(Block block, ResourceLocation id,
                                                   CallbackInfoReturnable<Optional<?>> cir) {
        if (id != null && "decorativepaths".equals(id.getNamespace())) {
            cir.setReturnValue(Optional.empty());
        }
    }
}
