package com.oscuridad.client;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.math.MathHelper;

/** Modelo del zombi de roca (generado desde Blockbench). Sirve para las dos variantes. */
public class CobbleZombieModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart head;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public CobbleZombieModel(ModelPart root) {
        super(root);
        this.head = root.getChild("cabeza");
        this.rightLeg = root.getChild("pierna_der");
        this.leftLeg = root.getChild("pierna_izq");
    }

    public static TexturedModelData oscuroData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData cabeza = root.addChild("cabeza", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F).uv(32, 14).cuboid(-4.5F, -6.0F, -5.0F, 9.0F, 1.0F, 1.0F), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        cabeza.addChild("corona_1", ModelPartBuilder.create().uv(32, 8).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F), ModelTransform.of(-2.0F, -10.0F, 0.0F, 0.0F, 0.0F, 0.2094F));
        cabeza.addChild("corona_2", ModelPartBuilder.create().uv(40, 8).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F), ModelTransform.of(1.0F, -10.0F, -2.0F, -0.1745F, 0.0F, -0.1396F));
        cabeza.addChild("corona_3", ModelPartBuilder.create().uv(48, 8).cuboid(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F), ModelTransform.of(2.0F, -9.5F, 2.0F, 0.1745F, 0.0F, -0.2094F));
        ModelPartData torso = root.addChild("torso", ModelPartBuilder.create().uv(16, 16).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        torso.addChild("roca_espalda", ModelPartBuilder.create().uv(0, 32).cuboid(-2.0F, -2.5F, -1.0F, 4.0F, 5.0F, 2.0F), ModelTransform.of(0.0F, 6.5F, 3.0F, 0.0F, 0.0F, -0.1396F));
        torso.addChild("roca_hombro_der", ModelPartBuilder.create().uv(32, 0).cuboid(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F), ModelTransform.of(-7.0F, -1.5F, 0.0F, 0.0F, 0.4363F, -0.2618F));
        torso.addChild("roca_hombro_izq", ModelPartBuilder.create().uv(44, 0).cuboid(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F), ModelTransform.of(7.0F, -1.5F, 0.0F, 0.0F, -0.3491F, 0.3142F));
        ModelPartData brazo_der = root.addChild("brazo_der", ModelPartBuilder.create().uv(40, 16).cuboid(-2.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F), ModelTransform.of(-6.0F, 2.0F, 0.0F, -1.5708F, 0.0F, 0.0F));
        ModelPartData brazo_izq = root.addChild("brazo_izq", ModelPartBuilder.create().uv(32, 48).cuboid(-2.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F), ModelTransform.of(6.0F, 2.0F, 0.0F, -1.5708F, 0.0F, 0.0F));
        ModelPartData pierna_der = root.addChild("pierna_der", ModelPartBuilder.create().uv(0, 16).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F), ModelTransform.of(-2.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        ModelPartData pierna_izq = root.addChild("pierna_izq", ModelPartBuilder.create().uv(16, 48).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F), ModelTransform.of(2.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        return TexturedModelData.of(data, 64, 64);
    }

    public static TexturedModelData consumidoData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData cabeza = root.addChild("cabeza", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F).uv(32, 14).cuboid(-4.5F, -5.5F, -5.0F, 9.0F, 1.0F, 1.0F), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        cabeza.addChild("corona_1", ModelPartBuilder.create().uv(32, 8).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F), ModelTransform.of(-2.5F, -10.0F, 0.0F, 0.0F, 0.0F, 0.3142F));
        cabeza.addChild("corona_2", ModelPartBuilder.create().uv(40, 8).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F), ModelTransform.of(1.0F, -10.0F, -2.0F, -0.2443F, 0.0F, -0.1745F));
        cabeza.addChild("corona_3", ModelPartBuilder.create().uv(48, 8).cuboid(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F), ModelTransform.of(2.5F, -9.5F, 2.0F, 0.2094F, 0.0F, -0.2793F));
        cabeza.addChild("corona_4", ModelPartBuilder.create().uv(56, 8).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F), ModelTransform.of(-1.0F, -10.0F, 3.0F, 0.2793F, 0.0F, 0.1396F));
        cabeza.addChild("corona_5", ModelPartBuilder.create().uv(32, 8).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F), ModelTransform.of(0.5F, -12.0F, 0.0F, -0.0698F, 0.0F, 0.0698F));
        ModelPartData torso = root.addChild("torso", ModelPartBuilder.create().uv(16, 16).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        torso.addChild("roca_espalda", ModelPartBuilder.create().uv(0, 32).cuboid(-2.0F, -2.5F, -1.0F, 4.0F, 5.0F, 2.0F), ModelTransform.of(0.0F, 6.5F, 3.0F, 0.0F, 0.0F, -0.1396F));
        torso.addChild("espina_1", ModelPartBuilder.create().uv(0, 48).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F), ModelTransform.of(0.0F, 2.0F, 5.0F, 0.3491F, 0.0F, 0.0F));
        torso.addChild("espina_2", ModelPartBuilder.create().uv(8, 48).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F), ModelTransform.of(0.0F, 7.0F, 5.0F, 0.4363F, 0.0F, 0.0F));
        torso.addChild("espina_3", ModelPartBuilder.create().uv(0, 56).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F), ModelTransform.of(0.0F, 12.0F, 3.0F, 0.6109F, 0.0F, 0.0F));
        torso.addChild("roca_hombro_der", ModelPartBuilder.create().uv(32, 0).cuboid(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F), ModelTransform.of(-7.0F, -1.5F, 0.0F, 0.0F, 0.4363F, -0.2618F));
        torso.addChild("roca_hombro_izq", ModelPartBuilder.create().uv(44, 0).cuboid(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F), ModelTransform.of(7.0F, -1.5F, 0.0F, 0.0F, -0.3491F, 0.3142F));
        torso.addChild("pua_hombro_der", ModelPartBuilder.create().uv(8, 56).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F), ModelTransform.of(-6.5F, -4.0F, 0.0F, 0.0F, 0.0F, 0.3491F));
        torso.addChild("pua_hombro_izq", ModelPartBuilder.create().uv(8, 56).cuboid(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F), ModelTransform.of(6.5F, -4.0F, 0.0F, 0.0F, 0.0F, -0.3491F));
        ModelPartData brazo_der = root.addChild("brazo_der", ModelPartBuilder.create().uv(40, 16).cuboid(-2.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F).uv(0, 40).cuboid(-1.5F, 10.5F, -1.0F, 1.0F, 2.0F, 1.0F).uv(4, 40).cuboid(0.5F, 10.5F, -1.0F, 1.0F, 2.0F, 1.0F).uv(8, 40).cuboid(-0.5F, 10.5F, 0.0F, 1.0F, 2.0F, 1.0F), ModelTransform.of(-6.0F, 2.0F, 0.0F, -1.5708F, 0.0F, 0.0F));
        ModelPartData brazo_izq = root.addChild("brazo_izq", ModelPartBuilder.create().uv(32, 48).cuboid(-2.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F).uv(12, 40).cuboid(-1.5F, 10.5F, -1.0F, 1.0F, 2.0F, 1.0F).uv(16, 40).cuboid(0.5F, 10.5F, -1.0F, 1.0F, 2.0F, 1.0F).uv(20, 40).cuboid(-0.5F, 10.5F, 0.0F, 1.0F, 2.0F, 1.0F), ModelTransform.of(6.0F, 2.0F, 0.0F, -1.5708F, 0.0F, 0.0F));
        ModelPartData pierna_der = root.addChild("pierna_der", ModelPartBuilder.create().uv(0, 16).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F), ModelTransform.of(-2.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        ModelPartData pierna_izq = root.addChild("pierna_izq", ModelPartBuilder.create().uv(16, 48).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F), ModelTransform.of(2.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        return TexturedModelData.of(data, 64, 64);
    }

    @Override
    public void setAngles(LivingEntityRenderState state) {
        super.setAngles(state);
        this.head.yaw = state.yawDegrees * 0.017453292F;
        this.head.pitch = state.pitch * 0.017453292F;
        this.rightLeg.pitch = MathHelper.cos(state.limbFrequency * 0.6662F) * 1.4F * state.limbAmplitudeMultiplier;
        this.leftLeg.pitch = MathHelper.cos(state.limbFrequency * 0.6662F + (float) Math.PI) * 1.4F * state.limbAmplitudeMultiplier;
    }
}
