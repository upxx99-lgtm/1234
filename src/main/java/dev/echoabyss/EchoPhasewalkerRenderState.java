package dev.echoabyss;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class EchoPhasewalkerRenderState extends LivingEntityRenderState {
    public int phaseState = 0;
    public int mood = 0; // 0 = calm, 1 = angry, 2 = hurt
}