package dev.bettersubtitles;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SubtitleScreen extends Screen {
    private final Screen parent;
    private Button value;
    public SubtitleScreen(Screen parent) { super(Component.literal("Better Subtitles")); this.parent = parent; }

    private void refresh() { value.setMessage(Component.literal("Background: " + SubtitleConfig.INSTANCE.backgroundOpacity + "%"
        + (SubtitleConfig.INSTANCE.backgroundOpacity == 0 ? " (none)" : ""))); }

    @Override
    protected void init() {
        SubtitleConfig c = SubtitleConfig.INSTANCE;
        int cx = this.width / 2, y = this.height / 2 - 30;
        addRenderableWidget(Button.builder(Component.literal("-"), b -> { c.backgroundOpacity = Math.max(0, c.backgroundOpacity - 10); refresh(); })
            .bounds(cx - 130, y, 30, 20).build());
        value = addRenderableWidget(Button.builder(Component.literal(""), b -> { c.backgroundOpacity = c.backgroundOpacity == 0 ? 100 : 0; refresh(); })
            .bounds(cx - 96, y, 192, 20).build());
        addRenderableWidget(Button.builder(Component.literal("+"), b -> { c.backgroundOpacity = Math.min(100, c.backgroundOpacity + 10); refresh(); })
            .bounds(cx + 100, y, 30, 20).build());
        refresh();
        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose()).bounds(cx - 100, y + 40, 200, 20).build());
    }

    @Override
    public void onClose() { SubtitleConfig.save(); this.minecraft.setScreen(parent); }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(this.font, this.title, this.width / 2, this.height / 2 - 60, 0xFFFFFFFF);
        g.drawCenteredString(this.font, "Click the middle button to toggle none / vanilla", this.width / 2, this.height / 2 - 6 + 66, 0xFFA0A0A0);
    }
}
