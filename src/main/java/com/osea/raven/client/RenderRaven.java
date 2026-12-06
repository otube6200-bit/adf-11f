package com.osea.raven.client;
import com.osea.raven.RavenMod;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderRaven extends Render {
    private static final ResourceLocation TEXTURE = new ResourceLocation(RavenMod.MODID, "textures/entity/raven.png");
    private final ModelRaven model = new ModelRaven();
    public RenderRaven() { shadowSize=1.8F; }
    protected ResourceLocation getEntityTexture(Entity entity) { return TEXTURE; }
    public void doRender(Entity entity,double x,double y,double z,float yaw,float partial) {
        GL11.glPushMatrix(); GL11.glTranslated(x,y,z); GL11.glRotatef(180F-yaw,0F,1F,0F);
        bindEntityTexture(entity);
        model.render(entity,0,0,entity.ticksExisted+partial,0,0,0.104F);
        GL11.glPopMatrix();
    }
}
