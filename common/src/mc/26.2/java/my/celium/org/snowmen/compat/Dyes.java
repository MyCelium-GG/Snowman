package my.celium.org.snowmen.compat;

import net.minecraft.world.item.DyeColor;

/** Dye colours and block sounds, which moved between Minecraft lines (this copy: 26.1 to 26.3). */
public final class Dyes {
    private Dyes() {
    }

    /** The dye's colour as used to tint textures (0xFFRRGGBB). */
    public static int textureColor(DyeColor color) {
        return color.getTextureDiffuseColor();
    }
}
