package dev.echoabyss;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class EchoGuardianRenderState extends LivingEntityRenderState {
    public int mood; // 0 = calm, 1 = angry, 2 = hurt
    public float attack;
}