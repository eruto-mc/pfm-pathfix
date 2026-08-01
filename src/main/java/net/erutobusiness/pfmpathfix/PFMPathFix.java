package net.erutobusiness.pfmpathfix;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

/**
 * PFM Path Fix — a one-fix compatibility mod.
 *
 * <p>It exists only to stop Paladin's Furniture from generating broken furniture out of
 * Decorative Paths blocks. All of the work happens in {@code StoneVariantRegistryMixin}.
 */
@Mod(PFMPathFix.MOD_ID)
public class PFMPathFix {

    public static final String MOD_ID = "pfmpathfix";
    public static final Logger LOGGER = LogUtils.getLogger();

    public PFMPathFix() {
        LOGGER.info("PFM Path Fix active: Decorative Paths blocks are excluded from PFM stone variants.");
    }
}
