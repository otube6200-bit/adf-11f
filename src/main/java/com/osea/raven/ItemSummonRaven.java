package com.osea.raven;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemSummonRaven extends Item {
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        if (!world.isRemote) {
            EntityRaven plane = new EntityRaven(world);
            plane.setPosition(player.posX, player.posY + 1.0D, player.posZ);
            world.spawnEntityInWorld(plane);
            EntityRavenUAV escort = new EntityRavenUAV(world);
            escort.setPosition(plane.posX + 2.0D, plane.posY + 1.5D, plane.posZ);
            world.spawnEntityInWorld(escort);
            player.mountEntity(plane);
            if (!player.capabilities.isCreativeMode) stack.stackSize--;
        }
        return stack;
    }
}
