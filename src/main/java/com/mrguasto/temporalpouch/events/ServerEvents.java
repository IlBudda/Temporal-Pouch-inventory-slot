package com.mrguasto.temporalpouch.events;

import com.mrguasto.temporalpouch.TemporalPouchMod;
import com.mrguasto.temporalpouch.command.TemporalPouchCommand;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber(modid = TemporalPouchMod.MODID)
public class ServerEvents {

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        TemporalPouchCommand.register(event.getDispatcher());
        TemporalPouchMod.LOGGER.info("Registered Temporal Pouch commands");
    }
}
