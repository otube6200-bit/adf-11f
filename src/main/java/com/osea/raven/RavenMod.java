package com.osea.raven;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

@Mod(modid = RavenMod.MODID, name = "ADF-11F Raven Flight", version = "1.0.0")
public class RavenMod {
    public static final String MODID = "raven";
    public static Item summonItem;
    public static Item tlsDisplayItem;
    @SidedProxy(clientSide = "com.osea.raven.client.ClientProxy", serverSide = "com.osea.raven.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.registerRenderers();
        summonItem = new ItemSummonRaven().setUnlocalizedName("summon_raven")
                .setTextureName(MODID + ":summon_raven")
                .setCreativeTab(CreativeTabs.tabTransport);
        GameRegistry.registerItem(summonItem, "summon_raven");
        EntityRegistry.registerModEntity(EntityRaven.class, "ADF11F_Raven", 1, this, 64, 1, true);
        EntityRegistry.registerModEntity(EntityRavenUAV.class, "ADF11F_UAV", 2, this, 64, 2, true);
        tlsDisplayItem = new ItemTLSDisplay().setCreativeTab(CreativeTabs.tabTransport);
        GameRegistry.registerItem(tlsDisplayItem, "tls_display");
    }
}
