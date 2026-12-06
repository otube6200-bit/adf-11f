package com.osea.raven;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

/** Non-combat, single-player flight prototype. No weapons or attack actions. */
public class EntityRaven extends Entity {
    private float throttle = 0.0F;
    /** Displayed aircraft durability pool; this non-combat build does not implement weapon damage. */
    private float ravenHealth = 100000.0F;
    private static final float MAX_RAVEN_HEALTH = 100000.0F;

    public EntityRaven(World world) {
        super(world);
        setSize(34.0F, 4.5F);
        preventEntitySpawning = true;
    }

    protected void entityInit() { }

    public void onUpdate() {
        super.onUpdate();
        if (riddenByEntity instanceof EntityPlayer) {
            EntityPlayer pilot = (EntityPlayer) riddenByEntity;
            rotationYaw = pilot.rotationYaw;
            rotationPitch = pilot.rotationPitch * 0.45F;
            throttle = Math.min(1.0F, throttle + 0.0125F);
            double speed = 0.10D + throttle * 0.75D;
            double yaw = Math.toRadians(rotationYaw);
            motionX = -Math.sin(yaw) * speed;
            motionZ = Math.cos(yaw) * speed;
            motionY = pilot.isSneaking() ? -0.18D : (pilot.moveForward > 0 ? Math.sin(Math.toRadians(-rotationPitch)) * speed : 0.0D);
        } else {
            motionX *= 0.96D; motionZ *= 0.96D; motionY -= 0.015D;
        }
        moveEntity(motionX, motionY, motionZ);
        if (onGround) { motionY = 0.0D; throttle = 0.0F; }
    }

    public boolean interactFirst(EntityPlayer player) {
        if (!worldObj.isRemote && (riddenByEntity == null || riddenByEntity == player)) player.mountEntity(this);
        return true;
    }

    public double getMountedYOffset() { return 0.8D; }

    /** Current displayed durability value for the Raven aircraft. */
    public float getRavenHealth() { return ravenHealth; }

    /** Maximum displayed durability value for the Raven aircraft. */
    public float getMaxRavenHealth() { return MAX_RAVEN_HEALTH; }

    protected void readEntityFromNBT(NBTTagCompound tag) {
        throttle = tag.getFloat("Throttle");
        ravenHealth = tag.hasKey("RavenHealth") ? tag.getFloat("RavenHealth") : MAX_RAVEN_HEALTH;
    }

    protected void writeEntityToNBT(NBTTagCompound tag) {
        tag.setFloat("Throttle", throttle);
        tag.setFloat("RavenHealth", ravenHealth);
    }
}
