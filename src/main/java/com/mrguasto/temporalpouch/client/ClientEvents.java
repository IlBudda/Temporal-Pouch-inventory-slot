package com.mrguasto.temporalpouch.client;

import com.mrguasto.temporalpouch.TemporalPouchMod;
import com.mrguasto.temporalpouch.attachment.ModAttachments;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

@EventBusSubscriber(modid = TemporalPouchMod.MODID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event) {
        if (event.getScreen() instanceof InventoryScreen inventoryScreen) {
            Player player = Minecraft.getInstance().player;
            if (player != null) {
                // Log per debug - ora lo slot è gestito nativamente dal mixin
                TemporalPouchMod.LOGGER.info("Inventory screen opened for player: {}", player.getName().getString());
                
                // Ottieni l'oggetto salvato nello slot personalizzato
                ItemStack temporalPouchStack = player.getData(ModAttachments.TEMPORAL_POUCH_SLOT);
                if (!temporalPouchStack.isEmpty()) {
                    TemporalPouchMod.LOGGER.info("Player has Temporal Pouch: {}", temporalPouchStack.getDisplayName().getString());
                }
            }
        }
    }
}
