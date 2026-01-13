package com.mrguasto.temporalpouch.attachment;

import com.mrguasto.temporalpouch.TemporalPouchMod;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import java.util.function.Supplier;

public class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = 
        DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, TemporalPouchMod.MODID);

    public static final Supplier<AttachmentType<ItemStack>> TEMPORAL_POUCH_SLOT =
        ATTACHMENT_TYPES.register("temporal_pouch_slot", () ->
            AttachmentType.builder(() -> ItemStack.EMPTY)
                .serialize(ItemStack.CODEC)
                .build()
        );
}
