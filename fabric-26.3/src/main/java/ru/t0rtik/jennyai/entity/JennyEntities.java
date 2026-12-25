package ru.t0rtik.jennyai.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import ru.t0rtik.jennyai.JennyAI;

public final class JennyEntities {
    private JennyEntities() {}

    private static final ResourceKey<EntityType<?>> JENNY_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(JennyAI.MOD_ID, "jenny"));

    public static final EntityType<JennyEntity> JENNY = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            JENNY_KEY,
            EntityType.Builder.of(JennyEntity::new, MobCategory.CREATURE)
                    .sized(0.62f, 1.82f)
                    .clientTrackingRange(10)
                    .build(JENNY_KEY)
    );

    public static void register() {
        FabricDefaultAttributeRegistry.register(JENNY, JennyEntity.createAttributes());
    }
}
