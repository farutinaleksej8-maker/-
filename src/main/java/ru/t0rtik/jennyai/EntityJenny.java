package ru.t0rtik.jennyai;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIFollowOwner;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class EntityJenny extends EntityTameable {
    private static final DataParameter<Integer> ANIMATION = EntityDataManager.createKey(EntityJenny.class, DataSerializers.VARINT);
    private boolean staying;
    private int animationTicks;

    public EntityJenny(World world) {
        super(world);
        setSize(0.55F, 1.85F);
        setTamed(true);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        dataManager.register(ANIMATION, 0);
    }

    @Override
    protected void initEntityAI() {
        tasks.addTask(1, new EntityAIFollowOwner(this, 1.05D, 3.0F, 1.8F));
        tasks.addTask(2, new EntityAIWander(this, 0.75D));
        tasks.addTask(3, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        tasks.addTask(4, new EntityAILookIdle(this));
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(24.0D);
        getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.28D);
    }

    public void setOwner(EntityPlayer player) {
        setTamed(true);
        setOwnerId(player.getUniqueID());
    }

    public boolean isStaying() { return staying; }
    public void setStaying(boolean value) { staying = value; }
    public int getAnimation() { return dataManager.get(ANIMATION); }

    public void playAnimation(int id) {
        dataManager.set(ANIMATION, id);
        animationTicks = 50;
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (!world.isRemote && animationTicks > 0) {
            animationTicks--;
            if (animationTicks == 0) dataManager.set(ANIMATION, 0);
        }
        if (staying && getOwner() != null && getDistanceSq(getOwner()) > 4.0D) {
            getNavigator().clearPath();
        }
        if (world.isRemote && isEntityAlive() && ticksExisted % 40 == 0) {
            world.spawnParticle(EnumParticleTypes.VILLAGER_HAPPY, posX, posY + height + 0.15D, posZ, 0.0D, 0.02D, 0.0D);
        }
    }

    @Override
    public boolean processInteract(EntityPlayer player, EnumHand hand) {
        if (!world.isRemote) {
            if (getOwnerId() == null || player.getUniqueID().equals(getOwnerId())) {
                setOwner(player);
                staying = !staying;
                player.sendMessage(new net.minecraft.util.text.TextComponentString(staying ? "§dJenny: §fХорошо, останусь здесь." : "§dJenny: §fИду за тобой!"));
            } else {
                player.sendMessage(new net.minecraft.util.text.TextComponentString("§dJenny: §fЯ уже сопровождаю другого игрока."));
            }
        }
        return true;
    }

    @Override public EntityAgeable createChild(EntityAgeable mate) { return null; }

    @Override public boolean canBeLeashedTo(EntityPlayer player) { return false; }
    @Override public boolean isBreedingItem(net.minecraft.item.ItemStack stack) { return false; }
}
