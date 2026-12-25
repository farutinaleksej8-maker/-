package ru.t0rtik.jennyai.client.render;

import com.geckolib.renderer.GeoEntityRenderer;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import ru.t0rtik.jennyai.entity.JennyEntity;

public final class JennyRenderer extends GeoEntityRenderer<JennyEntity, LivingEntityRenderState> {
    public JennyRenderer(EntityRendererProvider.Context context) {
        super(context, new JennyModel());
        this.shadowRadius = 0.35f;
    }

    @Override
    public void addRenderData(JennyEntity entity, Void relatedObject, LivingEntityRenderState renderState, float partialTick) {
        ((GeoRenderState) renderState).addGeckolibData(JennyModel.OUTFIT, entity.getOutfit());
    }
}
