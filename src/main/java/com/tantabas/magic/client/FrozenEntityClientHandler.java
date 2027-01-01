package com.tantabas.magic.client;

import com.tantabas.magic.TantabasMagic;
import com.tantabas.magic.network.FrozenEntitySync;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashSet;
import java.util.Set;

@Mod.EventBusSubscriber(
        modid = TantabasMagic.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE,
        value = Dist.CLIENT
)
public class FrozenEntityClientHandler {

    private static final Set<Integer> PENDING_ENTITIES =
            new HashSet<>();

    public static void handle(int entityId) {
        PENDING_ENTITIES.add(entityId);
        applyPending();
    }

    private static void applyPending() {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.level == null) {
            return;
        }

        PENDING_ENTITIES.removeIf(entityId -> {
            Entity entity = minecraft.level.getEntity(entityId);

            if (entity == null) {
                return false;
            }

            entity.getPersistentData().putBoolean(
                    FrozenEntitySync.FROZEN_TAG,
                    true
            );

            return true;
        });
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        applyPending();
    }
}
