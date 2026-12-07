package com.zigythebird.bendable_cuboids.mixin.playeranim;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.zigythebird.bendable_cuboids.impl.compatibility.PlayerBendHelper;
import com.zigythebird.playeranim.animation.cmm.MinecraftCustomBone;
import com.zigythebird.playeranimcore.animation.CustomModelBone;
import com.zigythebird.playeranimcore.animation.layered.IAnimation;
import com.zigythebird.playeranimcore.bones.CustomBone;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftCustomBone.class)
public abstract class MinecraftCustomBoneMixin_playerAnim extends CustomBone {
    private MinecraftCustomBoneMixin_playerAnim(String name, CustomModelBone data, String baseParent) {
        super(name, data, baseParent);
    }

    @Inject(
            method = "translateToBone(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/model/HumanoidModel;Lcom/zigythebird/playeranimcore/animation/layered/IAnimation;Lcom/zigythebird/playeranimcore/animation/layered/IAnimation;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/geom/ModelPart;translateAndRotate(Lcom/mojang/blaze3d/vertex/PoseStack;)V", ordinal = 1, shift = At.Shift.AFTER)
    )
    private void bc$bendWithArm(PoseStack poseStack, HumanoidModel<?> model, IAnimation stack, IAnimation owner, CallbackInfo ci, @Local(ordinal = 1) ModelPart arm) {
        // Items are held by the half of the arm that turns
        if ("right_item".equals(getBaseParent()) || "left_item".equals(getBaseParent())) {
            PlayerBendHelper.applyBendToMatrix(poseStack, arm);
        }
    }
}
