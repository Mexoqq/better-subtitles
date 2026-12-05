package dev.bettersubtitles.mixin;

import dev.bettersubtitles.SubtitleConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.SubtitleOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * The subtitle box is drawn with a plain GuiGraphics.fill() inside SubtitleOverlay.render().
 * We redirect that fill and either skip it (opacity 0) or scale its alpha.
 * require = 0: if a game update changes the method, the mod does nothing instead of crashing.
 */
@Mixin(SubtitleOverlay.class)
public class SubtitleOverlayMixin {
    @Redirect(method = "render", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V"), require = 0)
    private void bettersubtitles$background(GuiGraphics g, int x1, int y1, int x2, int y2, int color) {
        int pct = SubtitleConfig.INSTANCE.backgroundOpacity;
        if (pct <= 0) return;
        if (pct < 100) {
            int a = (int) (((color >>> 24) & 0xFF) * (pct / 100.0));
            color = (a << 24) | (color & 0x00FFFFFF);
        }
        g.fill(x1, y1, x2, y2, color);
    }
}
