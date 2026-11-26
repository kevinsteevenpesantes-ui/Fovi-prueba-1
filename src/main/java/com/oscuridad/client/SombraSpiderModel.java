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

/** Modelo de la araña de roca (generado desde Blockbench). */
public class SombraSpiderModel extends EntityModel<LivingEntityRenderState> {
    private static final float[] PHASE = {0.0F, (float) Math.PI, (float) (Math.PI / 2.0), (float) (Math.PI * 1.5)};
    private final ModelPart head;
    private final ModelPart[] leftLegs = new ModelPart[4];
    private final ModelPart[] rightLegs = new ModelPart[4];

    public SombraSpiderModel(ModelPart root) {
        super(root);
        this.head = root.getChild("cabeza");
        for (int i = 0; i < 4; i++) {
            this.leftLegs[i] = root.getChild("pata_izq_" + (i + 1));
            this.rightLegs[i] = root.getChild("pata_der_" + (i + 1));
        }
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData cabeza = root.addChild("cabeza", ModelPartBuilder.create().uv(0, 0).cuboid(-5.5F, -6.5F, -11.0F, 11.0F, 11.0F, 11.0F).uv(64, 34).cuboid(4.0F, 3.5F, -12.5F, 2.0F, 2.0F, 4.0F).uv(76, 34).cuboid(-6.0F, 3.5F, -12.5F, 2.0F, 2.0F, 4.0F), ModelTransform.of(0.0F, 12.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        cabeza.addChild("colmillo_izq", ModelPartBuilder.create().uv(64, 24).cuboid(-1.0F, -2.5F, -1.0F, 2.0F, 5.0F, 2.0F), ModelTransform.of(2.5F, 5.0F, -11.5F, 0.1396F, 0.0F, 0.1396F));
        cabeza.addChild("colmillo_der", ModelPartBuilder.create().uv(72, 24).cuboid(-1.0F, -2.5F, -1.0F, 2.0F, 5.0F, 2.0F), ModelTransform.of(-2.5F, 5.0F, -11.5F, 0.1396F, 0.0F, -0.1396F));
        cabeza.addChild("cuerno_izq", ModelPartBuilder.create().uv(82, 24).cuboid(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 3.0F), ModelTransform.of(2.5F, -8.5F, -6.5F, 0.2443F, 0.0F, -0.1745F));
        cabeza.addChild("cuerno_der", ModelPartBuilder.create().uv(94, 24).cuboid(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 3.0F), ModelTransform.of(-2.5F, -8.5F, -6.5F, 0.2443F, 0.0F, 0.1745F));
        ModelPartData cuello = root.addChild("cuello", ModelPartBuilder.create().uv(44, 0).cuboid(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F), ModelTransform.of(0.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        ModelPartData abdomen = root.addChild("abdomen", ModelPartBuilder.create().uv(0, 24).cuboid(-7.0F, -5.0F, 0.0F, 14.0F, 11.0F, 17.0F).uv(100, 34).cuboid(-2.0F, 0.0F, 17.0F, 4.0F, 4.0F, 3.0F), ModelTransform.of(0.0F, 12.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        abdomen.addChild("espina_1", ModelPartBuilder.create().uv(82, 24).cuboid(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 3.0F), ModelTransform.of(0.0F, -7.0F, 3.5F, -0.1745F, 0.0F, 0.0F));
        abdomen.addChild("espina_2", ModelPartBuilder.create().uv(94, 24).cuboid(-1.5F, -2.5F, -1.5F, 3.0F, 5.0F, 3.0F), ModelTransform.of(0.0F, -7.5F, 8.5F, -0.2443F, 0.0F, 0.0F));
        abdomen.addChild("espina_3", ModelPartBuilder.create().uv(106, 24).cuboid(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 3.0F), ModelTransform.of(0.0F, -7.0F, 13.5F, -0.3142F, 0.0F, 0.0F));
        abdomen.addChild("roca_izq", ModelPartBuilder.create().uv(64, 44).cuboid(-2.0F, -1.5F, -2.0F, 4.0F, 3.0F, 4.0F), ModelTransform.of(8.0F, -0.5F, 7.0F, 0.0F, 0.2618F, 0.1745F));
        abdomen.addChild("roca_der", ModelPartBuilder.create().uv(82, 44).cuboid(-2.0F, -1.5F, -2.0F, 4.0F, 3.0F, 4.0F), ModelTransform.of(-8.0F, 1.5F, 10.0F, 0.0F, -0.3491F, -0.2094F));
        ModelPartData pata_izq_1 = root.addChild("pata_izq_1", ModelPartBuilder.create(), ModelTransform.of(4.0F, 12.0F, -1.5F, 0.0F, 0.6981F, 0.0F));
        ModelPartData pata_izq_1_caida = pata_izq_1.addChild("pata_izq_1_caida", ModelPartBuilder.create().uv(76, 0).cuboid(0.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5585F));
        ModelPartData pata_izq_2 = root.addChild("pata_izq_2", ModelPartBuilder.create(), ModelTransform.of(4.0F, 12.0F, 0.0F, 0.0F, 0.2618F, 0.0F));
        ModelPartData pata_izq_2_caida = pata_izq_2.addChild("pata_izq_2_caida", ModelPartBuilder.create().uv(76, 0).cuboid(0.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5585F));
        ModelPartData pata_izq_3 = root.addChild("pata_izq_3", ModelPartBuilder.create(), ModelTransform.of(4.0F, 12.0F, 1.5F, 0.0F, -0.2618F, 0.0F));
        ModelPartData pata_izq_3_caida = pata_izq_3.addChild("pata_izq_3_caida", ModelPartBuilder.create().uv(76, 0).cuboid(0.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5585F));
        ModelPartData pata_izq_4 = root.addChild("pata_izq_4", ModelPartBuilder.create(), ModelTransform.of(4.0F, 12.0F, 3.0F, 0.0F, -0.6981F, 0.0F));
        ModelPartData pata_izq_4_caida = pata_izq_4.addChild("pata_izq_4_caida", ModelPartBuilder.create().uv(76, 0).cuboid(0.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5585F));
        ModelPartData pata_der_1 = root.addChild("pata_der_1", ModelPartBuilder.create(), ModelTransform.of(-4.0F, 12.0F, -1.5F, 0.0F, -0.6981F, 0.0F));
        ModelPartData pata_der_1_caida = pata_der_1.addChild("pata_der_1_caida", ModelPartBuilder.create().uv(76, 0).cuboid(-22.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5585F));
        ModelPartData pata_der_2 = root.addChild("pata_der_2", ModelPartBuilder.create(), ModelTransform.of(-4.0F, 12.0F, 0.0F, 0.0F, -0.2618F, 0.0F));
        ModelPartData pata_der_2_caida = pata_der_2.addChild("pata_der_2_caida", ModelPartBuilder.create().uv(76, 0).cuboid(-22.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5585F));
        ModelPartData pata_der_3 = root.addChild("pata_der_3", ModelPartBuilder.create(), ModelTransform.of(-4.0F, 12.0F, 1.5F, 0.0F, 0.2618F, 0.0F));
        ModelPartData pata_der_3_caida = pata_der_3.addChild("pata_der_3_caida", ModelPartBuilder.create().uv(76, 0).cuboid(-22.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5585F));
        ModelPartData pata_der_4 = root.addChild("pata_der_4", ModelPartBuilder.create(), ModelTransform.of(-4.0F, 12.0F, 3.0F, 0.0F, 0.6981F, 0.0F));
        ModelPartData pata_der_4_caida = pata_der_4.addChild("pata_der_4_caida", ModelPartBuilder.create().uv(76, 0).cuboid(-22.0F, -1.5F, -1.5F, 22.0F, 3.0F, 3.0F), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5585F));
        return TexturedModelData.of(data, 128, 64);
    }

    @Override
    public void setAngles(LivingEntityRenderState state) {
        super.setAngles(state);
        this.head.yaw = state.yawDegrees * 0.017453292F;
        this.head.pitch = state.pitch * 0.017453292F;
        float f = state.limbFrequency * 0.6662F;
        float amp = state.limbAmplitudeMultiplier;
        for (int i = 0; i < 4; i++) {
            float swing = -(MathHelper.cos(f * 2.0F + PHASE[i]) * 0.4F) * amp;
            float lift = Math.abs(MathHelper.sin(f + PHASE[i]) * 0.4F) * amp;
            this.rightLegs[i].yaw += swing;
            this.leftLegs[i].yaw -= swing;
            this.rightLegs[i].roll += lift;
            this.leftLegs[i].roll -= lift;
        }
    }
}
