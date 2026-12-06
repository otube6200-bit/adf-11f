package com.osea.raven;

import net.minecraft.item.Item;

/** Inactive decorative TLS console prop. No beam, targeting or firing behavior. */
public class ItemTLSDisplay extends Item {
    public ItemTLSDisplay() {
        super();
        setMaxStackSize(1);
        setUnlocalizedName("tls_display");
        setTextureName(RavenMod.MODID + ":tls_display");
    }
}
