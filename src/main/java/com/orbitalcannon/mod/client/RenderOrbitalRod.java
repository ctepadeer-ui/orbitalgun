package com.orbitalcannon.mod.client;

import com.orbitalcannon.mod.entity.EntityOrbitalRod;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderOrbitalRod extends Render<EntityOrbitalRod> {
    public RenderOrbitalRod(RenderManager renderManager) {
        super(renderManager);
    }

    @Override
    public void doRender(EntityOrbitalRod entity, double x, double y, double z, float yaw, float pt) {
        GlStateManager.pushMatrix();
        GlStateManager.translate(x, y, z);
        GlStateManager.disableTexture2D();
        GlStateManager.disableLighting();
        GlStateManager.color(1.0F, 0.65F, 0.1F, 1.0F);
        drawColumn(0.28, 3.2);
        GlStateManager.color(1.0F, 0.95F, 0.7F, 1.0F);
        drawColumn(0.14, 2.4);
        GlStateManager.enableLighting();
        GlStateManager.enableTexture2D();
        GlStateManager.popMatrix();
    }

    private void drawColumn(double halfWidth, double height) {
        Tessellator tess = Tessellator.getInstance();
        BufferBuilder buf = tess.getBuffer();
        buf.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION);
        buf.pos(-halfWidth, 0, halfWidth).endVertex();
        buf.pos(halfWidth, 0, halfWidth).endVertex();
        buf.pos(halfWidth, height, halfWidth).endVertex();
        buf.pos(-halfWidth, height, halfWidth).endVertex();
        buf.pos(halfWidth, 0, -halfWidth).endVertex();
        buf.pos(-halfWidth, 0, -halfWidth).endVertex();
        buf.pos(-halfWidth, height, -halfWidth).endVertex();
        buf.pos(halfWidth, height, -halfWidth).endVertex();
        tess.draw();
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityOrbitalRod entity) {
        return null;
    }
}
