package my.celium.org.snowmen.compat;

import net.minecraft.world.item.DyeColor;

/** Dye colours and block sounds, which moved between Minecraft lines (this copy: 26.4, where dye colours are no longer on DyeColor). */
public final class Dyes {
    private Dyes() {
    }

    /** The dye's colour as used to tint textures (0xFFRRGGBB), vanilla's values. */
    public static int textureColor(DyeColor color) {
        return switch (color) {
            case WHITE -> 0xFFF9FFFE;
            case ORANGE -> 0xFFF9801D;
            case MAGENTA -> 0xFFC74EBD;
            case LIGHT_BLUE -> 0xFF3AB3DA;
            case YELLOW -> 0xFFFED83D;
            case LIME -> 0xFF80C71F;
            case PINK -> 0xFFF38BAA;
            case GRAY -> 0xFF474F52;
            case LIGHT_GRAY -> 0xFF9D9D97;
            case CYAN -> 0xFF169C9C;
            case PURPLE -> 0xFF8932B8;
            case BLUE -> 0xFF3C44AA;
            case BROWN -> 0xFF835432;
            case GREEN -> 0xFF5E7C16;
            case RED -> 0xFFB02E26;
            case BLACK -> 0xFF1D1D21;
        };
    }
}
