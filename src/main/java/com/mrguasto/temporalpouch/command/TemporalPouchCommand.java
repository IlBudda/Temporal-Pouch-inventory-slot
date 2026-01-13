package com.mrguasto.temporalpouch.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mrguasto.temporalpouch.attachment.ModAttachments;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class TemporalPouchCommand {
    
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("temporalpouch")
            .then(Commands.literal("add")
                .executes(TemporalPouchCommand::addTemporalPouch))
            .then(Commands.literal("remove")
                .executes(TemporalPouchCommand::removeTemporalPouch))
            .then(Commands.literal("check")
                .executes(TemporalPouchCommand::checkTemporalPouch))
        );
    }
    
    private static int addTemporalPouch(CommandContext<CommandSourceStack> context) {
        if (context.getSource().getEntity() instanceof Player player) {
            // Per il test, aggiungiamo una bottiglia di vetro come placeholder
            ItemStack bottleStack = new ItemStack(Items.GLASS_BOTTLE);
            bottleStack.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME, Component.literal("Temporal Pouch (Test)"));
            
            player.setData(ModAttachments.TEMPORAL_POUCH_SLOT, bottleStack);
            context.getSource().sendSuccess(() -> Component.literal("Added Temporal Pouch to custom slot!"), false);
            return 1;
        }
        return 0;
    }
    
    private static int removeTemporalPouch(CommandContext<CommandSourceStack> context) {
        if (context.getSource().getEntity() instanceof Player player) {
            player.setData(ModAttachments.TEMPORAL_POUCH_SLOT, ItemStack.EMPTY);
            context.getSource().sendSuccess(() -> Component.literal("Removed Temporal Pouch from custom slot!"), false);
            return 1;
        }
        return 0;
    }
    
    private static int checkTemporalPouch(CommandContext<CommandSourceStack> context) {
        if (context.getSource().getEntity() instanceof Player player) {
            ItemStack stack = player.getData(ModAttachments.TEMPORAL_POUCH_SLOT);
            if (stack.isEmpty()) {
                context.getSource().sendSuccess(() -> Component.literal("Custom slot is empty"), false);
            } else {
                context.getSource().sendSuccess(() -> Component.literal("Custom slot contains: " + stack.getDisplayName().getString()), false);
            }
            return 1;
        }
        return 0;
    }
}
