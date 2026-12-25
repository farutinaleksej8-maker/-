package ru.t0rtik.jennyai;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelJenny extends ModelBase {
    public final ModelRenderer head, body, leftArm, rightArm, leftLeg, rightLeg, hairBack, hairLeft, hairRight;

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
        hairBack = new ModelRenderer(this, 0, 32);
        hairBack.addBox(-4.5F, -1F, 2F, 9, 10, 3, 0.2F);
        hairLeft = new ModelRenderer(this, 24, 32);
        hairLeft.addBox(-4.5F, -2F, -1F, 2, 10, 5, 0.1F);
        hairRight = new ModelRenderer(this, 24, 32);
        hairRight.mirror = true;
        hairRight.addBox(2.5F, -2F, -1F, 2, 10, 5, 0.1F);
    }

    @Override
    public void setRotationAngles(float limbSwing, float limbSwingAmount, float age, float yaw, float pitch, float scale, Entity entity) {
        head.rotateAngleY = yaw * 0.017453292F;
        head.rotateAngleX = pitch * 0.017453292F;
        float walk = (float)Math.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
        rightLeg.rotateAngleX = walk;
        leftLeg.rotateAngleX = -walk;
        rightArm.rotateAngleX = -walk * 0.65F;
        leftArm.rotateAngleX = walk * 0.65F;
        float idle = (float)Math.sin(age * 0.08F) * 0.035F;
        body.rotateAngleY = idle;
        head.rotateAngleZ = (float)Math.sin(age * 0.045F) * 0.025F;
        leftArm.rotateAngleZ = 0.04F + idle;
        rightArm.rotateAngleZ = -0.04F - idle;
        hairLeft.rotateAngleZ = idle * 0.6F;
        hairRight.rotateAngleZ = -idle * 0.6F;

        if (entity instanceof EntityJenny) {
            int animation = ((EntityJenny)entity).getAnimation();
            if (animation == 1) {
                rightArm.rotateAngleX = -2.6F + (float)Math.sin(age * 0.45F) * 0.35F;
                rightArm.rotateAngleZ = -0.25F;
                head.rotateAngleZ = -0.08F;
            } else if (animation == 2) {
                body.rotateAngleY = (float)Math.sin(age * 0.35F) * 0.18F;
                leftArm.rotateAngleX = (float)Math.sin(age * 0.35F) * 0.8F - 0.5F;
                rightArm.rotateAngleX = -(float)Math.sin(age * 0.35F) * 0.8F - 0.5F;
                leftArm.rotateAngleZ = 0.25F;
                rightArm.rotateAngleZ = -0.25F;
            } else if (animation == 3) {
                leftArm.rotateAngleX = -1.35F;
                rightArm.rotateAngleX = -1.35F;
                leftArm.rotateAngleZ = 0.35F;
                rightArm.rotateAngleZ = -0.35F;
                head.rotateAngleX -= 0.12F;
            } else if (animation == 4) {
                leftArm.rotateAngleX = -1.05F;
                rightArm.rotateAngleX = -1.05F;
                leftArm.rotateAngleZ = -0.42F;
                rightArm.rotateAngleZ = 0.42F;
                body.rotateAngleX = -0.06F;
            } else if (animation == 5) {
                body.rotateAngleX = 0.28F;
                head.rotateAngleX += 0.42F;
                leftArm.rotateAngleX = -0.15F;
                rightArm.rotateAngleX = -0.15F;
                leftArm.rotateAngleZ = 0.18F;
                rightArm.rotateAngleZ = -0.18F;
            } else if (animation == 6) {
                float laugh = (float)Math.sin(age * 0.7F);
                body.rotateAngleX = 0.08F + Math.abs(laugh) * 0.12F;
                head.rotateAngleZ = laugh * 0.13F;
                leftArm.rotateAngleX = -0.9F;
                rightArm.rotateAngleX = -0.9F;
                leftArm.rotateAngleZ = 0.22F;
                rightArm.rotateAngleZ = -0.22F;
            } else if (animation == 7) {
                float cheer = (float)Math.sin(age * 0.32F) * 0.12F;
                leftArm.rotateAngleX = -2.75F + cheer;
                rightArm.rotateAngleX = -2.75F - cheer;
                leftArm.rotateAngleZ = 0.18F;
                rightArm.rotateAngleZ = -0.18F;
                body.rotateAngleY = (float)Math.sin(age * 0.4F) * 0.08F;
            } else if (animation == 8) {
                rightArm.rotateAngleX = -2.15F;
                rightArm.rotateAngleZ = -0.48F;
                leftArm.rotateAngleX = -0.35F;
                head.rotateAngleX -= 0.08F;
                head.rotateAngleZ = (float)Math.sin(age * 0.18F) * 0.05F;
            }
        }
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch, float scale) {
        setRotationAngles(limbSwing, limbSwingAmount, age, yaw, pitch, scale, entity);
        head.render(scale); body.render(scale); leftArm.render(scale); rightArm.render(scale);
        leftLeg.render(scale); rightLeg.render(scale); hairBack.render(scale); hairLeft.render(scale); hairRight.render(scale);
    }
}
