package com.mesrszmit.sever.mixin;

import com.javic.slimpatch.entity.HumanPillagerEntity;
import com.tacz.guns.api.item.IGun;
import net.minecraft.client.model.AnimationUtils;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HumanoidModel.class, priority = 2000)
public abstract class HumanPillagerArmPoseMixin<T extends LivingEntity> {

    @Shadow @Final public ModelPart head;
    @Shadow @Final public ModelPart rightArm;
    @Shadow @Final public ModelPart leftArm;

    @Inject(method = "setupAnim", at = @At("TAIL"))
    private void sever$holdGunForHumanPillager(
            T entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch,
            CallbackInfo ci
    ) {
        if (entity instanceof HumanPillagerEntity && IGun.getIGunOrNull(entity.getMainHandItem()) != null) {
            boolean rightHanded = entity.getMainArm() == HumanoidArm.RIGHT;
            AnimationUtils.animateCrossbowHold(this.rightArm, this.leftArm, this.head, rightHanded);
        }
    }
}