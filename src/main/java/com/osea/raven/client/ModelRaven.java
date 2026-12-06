package com.osea.raven.client;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

/** Detailed, block-scale ADF-11F-inspired airframe. Model units are 1/16 block. */
public class ModelRaven extends ModelBase {
    private final ModelRenderer fuselage, nose, cockpit, leftWing, rightWing;
    private final ModelRenderer leftTail, rightTail, leftEngine, rightEngine;
    private final ModelRenderer leftFin, rightFin, leftCanard, rightCanard;
    private final ModelRenderer leftIntake, rightIntake, belly, spine;

    public ModelRaven() {
        textureWidth = 256; textureHeight = 256;
        // Long central ADF-11 nose/body, with a tapered stepped nose.
        fuselage = part(0,0); fuselage.addBox(-13F,-9F,-104F,26,18,170);
        nose = part(0,32); nose.addBox(-8F,-5F,-151F,16,10,49);
        ModelRenderer noseTip = part(0,48); noseTip.addBox(-4F,-3F,-166F,8,6,20);
        nose.addChild(noseTip);
        spine = part(0,64); spine.addBox(-7F,-12F,-82F,14,4,128);
        belly = part(0,80); belly.addBox(-10F,8F,-52F,20,5,112);
        cockpit = part(64,0); cockpit.addBox(-6F,-13F,-91F,12,5,31);

        // Broad cranked/delta RAW-F wing panels and layered control surfaces.
        leftWing = wing(true); rightWing = wing(false);
        leftTail = part(64,48); leftTail.addBox(-3F,-2F,37F,6,4,36); leftTail.setRotationPoint(-8F,0F,0F); leftTail.rotateAngleY=-0.16F;
        rightTail = part(64,48); rightTail.addBox(-3F,-2F,37F,6,4,36); rightTail.setRotationPoint(8F,0F,0F); rightTail.rotateAngleY=0.16F;
        leftFin = part(96,48); leftFin.addBox(-2F,-28F,33F,5,29,30); leftFin.setRotationPoint(-10F,-4F,0F); leftFin.rotateAngleZ=-0.12F;
        rightFin = part(96,48); rightFin.addBox(-3F,-28F,33F,5,29,30); rightFin.setRotationPoint(10F,-4F,0F); rightFin.rotateAngleZ=0.12F;
        leftCanard = part(128,0); leftCanard.addBox(-2F,-1F,-2F,4,2,29); leftCanard.setRotationPoint(-11F,-2F,-79F); leftCanard.rotateAngleY=-0.28F;
        rightCanard = part(128,0); rightCanard.addBox(-2F,-1F,-2F,4,2,29); rightCanard.setRotationPoint(11F,-2F,-79F); rightCanard.rotateAngleY=0.28F;

        // Twin engine nacelles and faceted intakes.
        leftEngine = part(128,48); leftEngine.addBox(-1F,-6F,-8F,14,13,87); leftEngine.setRotationPoint(-17F,1F,7F);
        rightEngine = part(128,48); rightEngine.addBox(-13F,-6F,-8F,14,13,87); rightEngine.setRotationPoint(17F,1F,7F);
        leftIntake = part(176,0); leftIntake.addBox(-1F,-8F,-19F,16,17,18); leftIntake.setRotationPoint(-17F,1F,9F);
        rightIntake = part(176,0); rightIntake.addBox(-15F,-8F,-19F,16,17,18); rightIntake.setRotationPoint(17F,1F,9F);
    }

    private ModelRenderer part(int u,int v) { ModelRenderer p=new ModelRenderer(this,u,v); p.setTextureSize(256,256); return p; }
    private ModelRenderer wing(boolean left) {
        ModelRenderer p=part(0,112);
        // Model forward is negative Z. Four overlapping tapered sections create a faceted planform.
        if(left) {
            p.addBox(-12F,-3F,-28F,24,6,104);
            p.addBox(-82F,-2F,-1F,76,4,83);
            p.addBox(-154F,-1F,28F,78,3,47);
            p.addBox(-116F,-1F,-26F,35,3,65);
        } else {
            p.addBox(-12F,-3F,-28F,24,6,104);
            p.addBox(6F,-2F,-1F,76,4,83);
            p.addBox(76F,-1F,28F,78,3,47);
            p.addBox(81F,-1F,-26F,35,3,65);
        }
        p.setRotationPoint(0F,0F,0F); return p;
    }

    @Override public void render(Entity entity,float limbSwing,float limbSwingAmount,float age,float headYaw,float headPitch,float scale) {
        fuselage.render(scale); nose.render(scale); cockpit.render(scale); spine.render(scale); belly.render(scale);
        leftWing.render(scale); rightWing.render(scale); leftTail.render(scale); rightTail.render(scale);
        leftFin.render(scale); rightFin.render(scale); leftCanard.render(scale); rightCanard.render(scale);
        leftEngine.render(scale); rightEngine.render(scale); leftIntake.render(scale); rightIntake.render(scale);
    }
}
