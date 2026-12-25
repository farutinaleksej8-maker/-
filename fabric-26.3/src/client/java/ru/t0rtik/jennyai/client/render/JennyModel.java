package ru.t0rtik.jennyai.client.render;

import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.model.DefaultedEntityGeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;
import ru.t0rtik.jennyai.JennyAI;
import ru.t0rtik.jennyai.entity.JennyEntity;

public final class JennyModel extends DefaultedEntityGeoModel<JennyEntity> {
    public static final DataTicket<Integer> OUTFIT =
            DataTicket.create("jennyai_outfit", Integer.class);

    public JennyModel() {
        super(Identifier.fromNamespaceAndPath(JennyAI.MOD_ID, "jenny"));
    }

    @Override
    public Identifier getTextureResource(GeoRenderState state) {
        int outfit = state.getOrDefaultGeckolibData(OUTFIT, 0);
        String texture = switch (outfit) {
            case 1 -> "jenny_beach";
            case 2 -> "jenny_boss";
            case 3 -> "jenny_lingerie";
            default -> "jenny_winter";
        };
        return Identifier.fromNamespaceAndPath(JennyAI.MOD_ID, "textures/entity/" + texture + ".png");
    }
}
