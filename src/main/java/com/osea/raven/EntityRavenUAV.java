package com.osea.raven;

import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import java.util.List;

/** Decorative, non-combat companion drone. No targeting, projectiles or damage. */
public class EntityRavenUAV extends Entity {
    private int orbitTick = 0;

    public EntityRavenUAV(World world) {
        super(world);
        setSize(0.45F, 0.20F);
        noClip = true;
    }

    protected void entityInit() { }

    public void onUpdate() {
        super.onUpdate();
        orbitTick++;
        List nearby = worldObj.getEntitiesWithinAABB(EntityRaven.class,
            boundingBox.expand(64.0D, 32.0D, 64.0D));
        if (nearby.isEmpty()) {
            setDead();
            return;
        }
        Entity target = (Entity) nearby.get(0);
        double angle = orbitTick * 0.035D;
        setPosition(target.posX + Math.cos(angle) * 2.4D,
            target.posY + 1.4D + Math.sin(angle * 2.0D) * 0.25D,
            target.posZ + Math.sin(angle) * 2.4D);
        rotationYaw = target.rotationYaw;
    }

    protected void readEntityFromNBT(NBTTagCompound tag) {
        orbitTick = tag.getInteger("OrbitTick");
    }

    protected void writeEntityToNBT(NBTTagCompound tag) {
        tag.setInteger("OrbitTick", orbitTick);
    }
}
