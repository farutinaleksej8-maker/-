package ru.t0rtik.jennyai.entity;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.constant.DefaultAnimations;
import com.geckolib.util.GeckoLibUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.UUID;

public class JennyEntity extends PathfinderMob implements GeoEntity {
    private static final EntityDataAccessor<Integer> OUTFIT =
            SynchedEntityData.defineId(JennyEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EMOTE =
            SynchedEntityData.defineId(JennyEntity.class, EntityDataSerializers.INT);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private UUID followTarget;
    private int emoteTicks;

    public JennyEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        setCustomName(Component.literal("Jenny"));
        setCustomNameVisible(false);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 40.0)
                .add(Attributes.MOVEMENT_SPEED, 0.30)
                .add(Attributes.FOLLOW_RANGE, 40.0);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(OUTFIT, 0);
        builder.define(EMOTE, 0);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(5, new RandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12.0f));
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide() && followTarget != null && tickCount % 8 == 0) {
            Player target = level().getPlayerByUUID(followTarget);
            if (target == null || !target.isAlive()) {
                followTarget = null;
                getNavigation().stop();
            } else if (distanceToSqr(target) > 7.0) {
                getNavigation().moveTo(target, 1.18);
            } else {
                getNavigation().stop();
            }
        }

        if (!level().isClientSide() && emoteTicks > 0 && --emoteTicks == 0) {
            entityData.set(EMOTE, 0);
        }
    }

    public int getOutfit() {
        return entityData.get(OUTFIT);
    }

    public void setOutfit(int outfit) {
        entityData.set(OUTFIT, Math.floorMod(outfit, 4));
    }

    public int getEmote() {
        return entityData.get(EMOTE);
    }

    public void playEmote(int emote) {
        entityData.set(EMOTE, emote);
        emoteTicks = emote == 4 ? 90 : 50;
    }

    public void follow(Player player) {
        followTarget = player.getUUID();
        playEmote(1);
    }

    public void stay() {
        followTarget = null;
        getNavigation().stop();
        playEmote(2);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (hand == InteractionHand.MAIN_HAND && !level().isClientSide()) {
            if (followTarget == null) {
                follow(player);
                player.displayClientMessage(Component.literal("§dJenny: §fЯ рядом, не отставай от меня ♥"), true);
            } else {
                stay();
                player.displayClientMessage(Component.literal("§dJenny: §fХорошо, подожду здесь."), true);
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>("JennyMovement", 5, state -> {
            String animation;
            if (getEmote() != 0) {
                animation = switch (getEmote()) {
                    case 1 -> "animation.jenny.wave";
                    case 2 -> "animation.jenny.heart";
                    case 3 -> "animation.jenny.hug";
                    case 4 -> "animation.jenny.kiss";
                    case 5 -> "animation.jenny.dance";
                    default -> "animation.jenny.idle";
                };
            } else {
                animation = state.isMoving() ? "animation.jenny.walk" : "animation.jenny.idle";
            }
            return state.setAndContinue(RawAnimation.begin().thenLoop(animation));
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
