package ru.t0rtik.jennyai;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.ResourceLocation;

public class RenderJenny extends RenderLiving<EntityJenny> {
    private final ResourceLocation texture;

    public RenderJenny(RenderManager manager) {
        super(manager, new ModelJenny(), 0.35F);
        this.texture = Minecraft.getMinecraft().getTextureManager().getDynamicTextureLocation(
            "jennyai_generated", new DynamicTexture(createTexture()));
    }

    private static BufferedImage createTexture() {
        BufferedImage image = new BufferedImage(128, 128, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(244, 202, 171)); g.fillRect(0, 0, 128, 128);

        // Head and face UV area.
        g.setColor(new Color(245, 204, 174)); g.fillRoundRect(0, 0, 32, 16, 3, 3);
        g.setColor(new Color(220, 125, 55)); g.fillRect(0, 0, 32, 4);
        g.fillRect(0, 0, 5, 10); g.fillRect(27, 0, 5, 10);
        g.setColor(new Color(255, 231, 207)); g.fillRect(7, 5, 18, 8);
        g.setColor(new Color(105, 61, 43)); g.fillRect(10, 8, 3, 2); g.fillRect(20, 8, 3, 2);
        g.setColor(new Color(190, 87, 100)); g.fillRect(15, 12, 3, 1);

        // Orange hair strands and back hair.
        g.setColor(new Color(222, 125, 48)); g.fillRect(0, 32, 36, 16);
        g.setColor(new Color(244, 158, 69)); g.fillRect(3, 33, 5, 13); g.fillRect(15, 32, 4, 15);
        g.setColor(new Color(176, 86, 39)); g.fillRect(9, 33, 3, 14); g.fillRect(25, 32, 4, 15);

        // Purple outfit, sleeves and boots.
        g.setColor(new Color(112, 75, 165)); g.fillRect(32, 0, 24, 24);
        g.setColor(new Color(155, 119, 205)); g.fillRect(34, 1, 20, 5);
        g.setColor(new Color(232, 220, 245)); g.fillRect(42, 7, 4, 13);
        g.setColor(new Color(112, 75, 165)); g.fillRect(56, 0, 16, 16);
        g.setColor(new Color(245, 204, 174)); g.fillRect(58, 7, 12, 9);
        g.setColor(new Color(112, 75, 165)); g.fillRect(72, 0, 16, 16);
        g.setColor(new Color(155, 119, 205)); g.fillRect(74, 1, 12, 5);

        g.dispose();
        return image;
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityJenny entity) {
        return texture;
    }
}
