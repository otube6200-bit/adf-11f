package com.osea.raven.client;
import com.osea.raven.EntityRaven;
import com.osea.raven.EntityRavenUAV;
import cpw.mods.fml.client.registry.RenderingRegistry;
import com.osea.raven.CommonProxy;
import cpw.mods.fml.common.FMLCommonHandler;

public class ClientProxy extends CommonProxy {
    @Override public void registerRenderers() {
        RenderingRegistry.registerEntityRenderingHandler(EntityRaven.class, new RenderRaven());
        RenderingRegistry.registerEntityRenderingHandler(EntityRavenUAV.class, new RenderRavenUAV());
        FMLCommonHandler.instance().bus().register(new RavenCockpitHUD());
    }
}
