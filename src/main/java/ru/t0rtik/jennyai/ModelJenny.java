package ru.t0rtik.jennyai;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelJenny extends ModelBase {
    public final ModelRenderer head;
    public final ModelRenderer body;
    public final ModelRenderer leftArm;
    public final ModelRenderer rightArm;
    public final ModelRenderer leftLeg;
    public final ModelRenderer rightLeg;
    public final ModelRenderer hairBack;
    public final ModelRenderer hairLeft;
    public final ModelRenderer hairRight;

    public ModelJenny() {
        textureWidth = 128;
        textureHeight = 128;
        head = new ModelRenderer(this, 0, 0);
        head.addBox(-4F, -8F, -4F, 8, 8, 8, 0.0F);
        head.setRotationPoint(0F, 0F, 0F);

        body = new ModelRenderer(this, 32, 0);
        body.addBox(-4F, 0F, -2F, 8, 12, 4, 0.0F);
        body.setRotationPoint(0F, 0F, 0F);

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
        hairBack.setRotationPoint(0F, 0F, 0F);
        hairLeft = new ModelRenderer(this, 24, 32);
        hairLeft.addBox(-4.5F, -2F, -1F, 2, 10, 5, 0.1F);
        hairLeft.setRotationPoint(0F, 0F, 0F);
        hairRight = new ModelRenderer(this, 24, 32);
        hairRight.mirror = true;
        hairRight.addBox(2.5F, -2F, -1F, 2, 10, 5, 0.1F);
        hairRight.setRotationPoint(0F, 0F, 0F);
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
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch, float scale) {
        setRotationAngles(limbSwing, limbSwingAmount, age, yaw, pitch, scale, entity);
        head.render(scale);
        body.render(scale);
        leftArm.render(scale);
        rightArm.render(scale);
        leftLeg.render(scale);
        rightLeg.render(scale);
        hairBack.render(scale);
        hairLeft.render(scale);
        hairRight.render(scale);
    }
}
