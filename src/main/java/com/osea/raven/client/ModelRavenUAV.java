package com.osea.raven.client;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelRavenUAV extends ModelBase {
    private final ModelRenderer body, wingL, wingR, tailL, tailR;
    public ModelRavenUAV() {
        textureWidth=64; textureHeight=32;
        body=new ModelRenderer(this,0,0); body.addBox(-2F,-2F,-12F,4,4,24);
        wingL=new ModelRenderer(this,0,12); wingL.addBox(-25F,-1F,-3F,24,2,12);
        wingR=new ModelRenderer(this,0,12); wingR.addBox(1F,-1F,-3F,24,2,12);
        tailL=new ModelRenderer(this,0,0); tailL.addBox(-12F,0F,7F,10,1,6);
        tailR=new ModelRenderer(this,0,0); tailR.addBox(2F,0F,7F,10,1,6);
    }
    @Override public void render(Entity e,float a,float b,float c,float d,float f,float s) { body.render(s); wingL.render(s); wingR.render(s); tailL.render(s); tailR.render(s); }
}
