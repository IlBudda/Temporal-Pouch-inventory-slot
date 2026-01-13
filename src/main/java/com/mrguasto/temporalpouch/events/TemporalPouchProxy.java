package com.mrguasto.temporalpouch.events;

import com.mrguasto.temporalpouch.TemporalPouchMod;
import com.mrguasto.temporalpouch.attachment.ModAttachments;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(modid = TemporalPouchMod.MODID)
public class TemporalPouchProxy {
    
    // Evento per debug e logging
    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        ItemStack temporalPouchStack = player.getData(ModAttachments.TEMPORAL_POUCH_SLOT);
        
        if (!temporalPouchStack.isEmpty()) {
            TemporalPouchMod.LOGGER.info("Player {} logged in with Temporal Pouch: {}", 
                player.getName().getString(), temporalPouchStack.getDisplayName().getString());
        }
    }
    
    // Evento per sincronizzare eventuali modifiche
    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if (event.isWasDeath()) {
            // Mantieni l'oggetto dopo la morte se configurato
            Player oldPlayer = event.getOriginal();
            Player newPlayer = event.getEntity();
            
            ItemStack temporalPouchStack = oldPlayer.getData(ModAttachments.TEMPORAL_POUCH_SLOT);
            if (!temporalPouchStack.isEmpty()) {
                newPlayer.setData(ModAttachments.TEMPORAL_POUCH_SLOT, temporalPouchStack.copy());
                TemporalPouchMod.LOGGER.info("Transferred Temporal Pouch after death for player: {}", 
                    newPlayer.getName().getString());
            }
        }
    }
}
