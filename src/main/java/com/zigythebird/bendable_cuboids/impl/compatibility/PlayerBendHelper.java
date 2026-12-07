package com.zigythebird.bendable_cuboids.impl.compatibility;

import com.mojang.blaze3d.vertex.PoseStack;
import com.zigythebird.bendable_cuboids.api.BendableCube;
import com.zigythebird.bendable_cuboids.api.BendableModelPart;
import com.zigythebird.bendable_cuboids.impl.BendUtil;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.Direction;

public class PlayerBendHelper {
    public static void resetBend(ModelPart modelPart) {
        PlayerBendHelper.bend(modelPart, 0);
    }

    public static void bend(ModelPart modelPart, float rotation) {
        BendableCube cube = ((BendableModelPart) modelPart).bc$getCuboid(0);
        if (cube == null) return;
        cube.applyBend(rotation);
    }

    public static void applyTorsoBendToMatrix(PoseStack poseStack, float bend) {
        BendUtil.applyBendToMatrix(poseStack, 0, 0.375F, 0, bend);
    }

    /**
     * Moves the pose stack, set up in the part's space, onto the half of the part's cuboid that the bend turns.
     */
    public static void applyBendToMatrix(PoseStack poseStack, ModelPart modelPart) {
        BendableCube cube = ((BendableModelPart) modelPart).bc$getCuboid(0);
        if (cube == null || cube.getBend() == 0) return;
        BendUtil.applyBendToMatrix(poseStack, cube.getBendX() / 16, cube.getBendY() / 16, cube.getBendZ() / 16, cube.getBend());
    }
}
