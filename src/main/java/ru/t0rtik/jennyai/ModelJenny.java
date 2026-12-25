package ru.t0rtik.jennyai;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

/**
 * Lightweight animated Jenny model for Forge 1.12.2.
 * All angles are reset on every render so temporary emotes cannot leave
 * the model stuck in a pose after the animation ends.
 */
public class ModelJenny extends ModelBase {
    public final ModelRenderer head, body, leftArm, rightArm, leftLeg, rightLeg;
    public final ModelRenderer hairBack, hairLeft, hairRight, hairFringe;

    public ModelJenny() {
        textureWidth = 128;
        textureHeight = 128;

        head = new ModelRenderer(this, 0, 0);
        head.addBox(-4F, -8F, -4F, 8, 8, 8, 0.0F);

        body = new ModelRenderer(this, 32, 0);
        body.addBox(-4F, 0F, -2F, 8, 12, 4, 0.0F);

        rightArm = new ModelRenderer(this, 56, 0);
        rightArm.addBox(-1.5F, -2F, -2F, 3, 12, 4, 0.0F);
        rightArm.setRotationPoint(-5F, 2F, 0F);

        leftArm = new ModelRenderer(this, 56, 0);
        leftArm.mirror = true;
        leftArm.addBox(-1.5F, -2F, -2F, 3, 12, 4, 0.0F);
        leftArm.setRotationPoint(5F, 2F, 0F);

        rightLeg = new ModelRenderer(this, 72, 0);
        rightLeg.addBox(-2F, 0F, -2F, 4, 12, 4, 0.0F);
        rightLeg.setRotationPoint(-2F, 12F, 0F);

        leftLeg = new ModelRenderer(this, 72, 0);
        leftLeg.mirror = true;
        leftLeg.addBox(-2F, 0F, -2F, 4, 12, 4, 0.0F);
        leftLeg.setRotationPoint(2F, 12F, 0F);

        // Hair is attached to the head so it follows head turns and emotes.
        hairBack = new ModelRenderer(this, 0, 32);
        hairBack.addBox(-4.5F, -1F, 2F, 9, 10, 3, 0.2F);
        hairLeft = new ModelRenderer(this, 24, 32);
        hairLeft.addBox(-4.5F, -2F, -1F, 2, 10, 5, 0.1F);
        hairRight = new ModelRenderer(this, 24, 32);
        hairRight.mirror = true;
        hairRight.addBox(2.5F, -2F, -1F, 2, 10, 5, 0.1F);
        hairFringe = new ModelRenderer(this, 0, 32);
        hairFringe.addBox(-4.1F, -8.2F, -4.45F, 8, 3, 1, 0.12F);
        head.addChild(hairBack);
        head.addChild(hairFringe);
        head.addChild(hairLeft);
        head.addChild(hairRight);
    }

    @Override
    public void setRotationAngles(float limbSwing, float limbSwingAmount, float age,
                                  float yaw, float pitch, float scale, Entity entity) {
        // Reset every part first. This prevents a bow/dance pose persisting
        // after the synced animation ID returns to zero.
        head.rotateAngleX = pitch * 0.017453292F;
        head.rotateAngleY = yaw * 0.017453292F;
        head.rotateAngleZ = 0F;
        body.rotateAngleX = 0F;
        body.rotateAngleY = 0F;
        body.rotateAngleZ = 0F;
        leftArm.rotateAngleX = 0F;
        leftArm.rotateAngleY = 0F;
        leftArm.rotateAngleZ = 0.04F;
        rightArm.rotateAngleX = 0F;
        rightArm.rotateAngleY = 0F;
        rightArm.rotateAngleZ = -0.04F;
        leftLeg.rotateAngleX = 0F;
        leftLeg.rotateAngleY = 0F;
        leftLeg.rotateAngleZ = 0F;
        rightLeg.rotateAngleX = 0F;
        rightLeg.rotateAngleY = 0F;
        rightLeg.rotateAngleZ = 0F;
        hairBack.rotateAngleX = 0F;
        hairBack.rotateAngleY = 0F;
        hairBack.rotateAngleZ = 0F;
        hairLeft.rotateAngleX = 0F;
        hairLeft.rotateAngleY = 0F;
        hairLeft.rotateAngleZ = 0F;
        hairRight.rotateAngleX = 0F;
        hairRight.rotateAngleY = 0F;
        hairRight.rotateAngleZ = 0F;
        hairFringe.rotateAngleX = 0F;
        hairFringe.rotateAngleY = 0F;
        hairFringe.rotateAngleZ = 0F;

        float walk = (float)Math.cos(limbSwing * 0.6662F) * 1.25F * limbSwingAmount;
        rightLeg.rotateAngleX = walk;
        leftLeg.rotateAngleX = -walk;
        rightArm.rotateAngleX = -walk * 0.55F;
        leftArm.rotateAngleX = walk * 0.55F;

        float idle = (float)Math.sin(age * 0.08F);
        body.rotateAngleY = idle * 0.025F;
        body.rotateAngleX = (float)Math.sin(age * 0.10F) * 0.012F;
        head.rotateAngleZ += (float)Math.sin(age * 0.045F) * 0.018F;
        hairLeft.rotateAngleZ = (float)Math.sin(age * 0.11F) * 0.025F;
        hairRight.rotateAngleZ = -hairLeft.rotateAngleZ;

        if (!(entity instanceof EntityJenny)) return;

        int animation = ((EntityJenny)entity).getAnimation();
        float wave = (float)Math.sin(age * 0.45F);
        float dance = (float)Math.sin(age * 0.35F);
        switch (animation) {
            case 1: // Wave
                rightArm.rotateAngleX = -2.55F + wave * 0.28F;
                rightArm.rotateAngleZ = -0.22F;
                rightArm.rotateAngleY = (float)Math.sin(age * 0.7F) * 0.12F;
                head.rotateAngleZ -= 0.06F;
                break;
            case 2: // Dance
                body.rotateAngleY = (float)Math.sin(age * 0.42F) * 0.20F;
                body.rotateAngleX = (float)Math.sin(age * 0.70F) * 0.06F;
                leftArm.rotateAngleX = -0.55F + dance * 0.75F;
                rightArm.rotateAngleX = -0.55F - dance * 0.75F;
                leftArm.rotateAngleZ = 0.28F;
                rightArm.rotateAngleZ = -0.28F;
                leftLeg.rotateAngleX = (float)Math.sin(age * 0.7F) * 0.45F;
                rightLeg.rotateAngleX = -leftLeg.rotateAngleX;
                break;
            case 3: // Heart gesture
                leftArm.rotateAngleX = -1.35F;
                rightArm.rotateAngleX = -1.35F;
                leftArm.rotateAngleZ = 0.35F;
                rightArm.rotateAngleZ = -0.35F;
                head.rotateAngleX -= 0.12F;
                break;
            case 4: // Hug
                leftArm.rotateAngleX = -1.05F;
                rightArm.rotateAngleX = -1.05F;
                leftArm.rotateAngleZ = -0.42F;
                rightArm.rotateAngleZ = 0.42F;
                body.rotateAngleX = -0.06F;
                break;
            case 5: // Bow
                body.rotateAngleX = 0.34F;
                head.rotateAngleX += 0.42F;
                leftArm.rotateAngleX = -0.15F;
                rightArm.rotateAngleX = -0.15F;
                leftArm.rotateAngleZ = 0.18F;
                rightArm.rotateAngleZ = -0.18F;
                break;
            case 6: // Laugh
                float laugh = (float)Math.sin(age * 0.7F);
                body.rotateAngleX = 0.08F + Math.abs(laugh) * 0.12F;
                head.rotateAngleZ += laugh * 0.13F;
                leftArm.rotateAngleX = -0.9F;
                rightArm.rotateAngleX = -0.9F;
                leftArm.rotateAngleZ = 0.22F;
                rightArm.rotateAngleZ = -0.22F;
                break;
            case 7: // Cheer
                float cheer = (float)Math.sin(age * 0.32F) * 0.12F;
                leftArm.rotateAngleX = -2.75F + cheer;
                rightArm.rotateAngleX = -2.75F - cheer;
                leftArm.rotateAngleZ = 0.18F;
                rightArm.rotateAngleZ = -0.18F;
                body.rotateAngleY = (float)Math.sin(age * 0.4F) * 0.08F;
                break;
            case 8: // Air kiss
                rightArm.rotateAngleX = -2.15F + (float)Math.sin(age * 0.35F) * 0.08F;
                rightArm.rotateAngleZ = -0.48F;
                leftArm.rotateAngleX = -0.35F;
                head.rotateAngleX -= 0.08F;
                head.rotateAngleZ += (float)Math.sin(age * 0.18F) * 0.05F;
                break;
            default:
                break;
        }
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float age,
                      float yaw, float pitch, float scale) {
        setRotationAngles(limbSwing, limbSwingAmount, age, yaw, pitch, scale, entity);
        head.render(scale);
        body.render(scale);
        leftArm.render(scale);
        rightArm.render(scale);
        leftLeg.render(scale);
        rightLeg.render(scale);
    }
}
