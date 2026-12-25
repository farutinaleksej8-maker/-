package ru.t0rtik.jennyai;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderJenny extends RenderLiving<EntityJenny> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("jennyai:textures/entity/jenny.png");

    public RenderJenny(RenderManager manager) {
        super(manager, new ModelJenny(), 0.35F);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityJenny entity) {
        return TEXTURE;
    }
}
