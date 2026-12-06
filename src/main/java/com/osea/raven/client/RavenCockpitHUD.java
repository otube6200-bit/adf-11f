package com.osea.raven.client;

import com.osea.raven.EntityRaven;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import org.lwjgl.opengl.GL11;

/** COFFIN-inspired, original cockpit overlay. Draws only while the player rides a Raven. */
public class RavenCockpitHUD extends Gui {
    private final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Post event) {
        if (event.type != RenderGameOverlayEvent.ElementType.ALL) return;
        EntityPlayer player = mc.thePlayer;
        if (player == null || !(player.ridingEntity instanceof EntityRaven)) return;

        ScaledResolution res = new ScaledResolution(mc, mc.displayWidth, mc.displayHeight);
        int w = res.getScaledWidth();
        int h = res.getScaledHeight();
        FontRenderer font = mc.fontRenderer;
        GL11.glPushMatrix();
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glEnable(GL11.GL_BLEND);
        int cyan = 0xFF72E8F2;
        int dim = 0xAA72E8F2;

        // Minimal COFFIN-style framing and flight symbology.
        drawRect(12, 12, w - 12, 13, dim);
        drawRect(12, h - 13, w - 12, h - 12, dim);
        drawRect(12, 12, 13, h - 12, dim);
        drawRect(w - 13, 12, w - 12, h - 12, dim);
        drawCenteredString(font, "ADF-11F  //  COFFIN FLIGHT SYSTEM", w / 2, 18, cyan);
        drawCenteredString(font, "+", w / 2, h / 2 - 4, cyan);
        drawCenteredString(font, "FLIGHT DATA", 62, 34, cyan);
        font.drawString("ALT  " + (int)player.posY + " m", 24, 48, 0xFFE4FBFF);
        font.drawString("SPD  --", 24, 60, 0xFFE4FBFF);
        font.drawString("THR  AUTO", 24, 72, 0xFFE4FBFF);
        EntityRaven raven = (EntityRaven) player.ridingEntity;
        font.drawString("AIRFRAME HP  " + (int)raven.getRavenHealth() + " / " +
                (int)raven.getMaxRavenHealth(), 24, 84, 0xFFE4FBFF);
        font.drawString("PILOT LINK  ACTIVE", w - 142, 34, cyan);
        font.drawString("UAV LINK  STANDBY", w - 142, 46, dim);
        drawCenteredString(font, "E : DISEMBARK", w / 2, h - 25, dim);

        GL11.glDisable(GL11.GL_BLEND);
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        GL11.glPopMatrix();
    }
}
