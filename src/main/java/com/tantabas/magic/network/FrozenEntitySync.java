package com.tantabas.magic.network;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.PacketDistributor;

public class FrozenEntitySync {

    public static final String FROZEN_TAG = "tantabasmagic_frozen";

    public static void freeze(Entity entity) {
        if (entity == null || entity.level().isClientSide()) {
            return;
        }

        entity.getPersistentData().putBoolean(FROZEN_TAG, true);
        entity.setDeltaMovement(0, 0, 0);
        entity.hurtMarked = true;

        for (ServerPlayer player :
                entity.level().getServer().getPlayerList().getPlayers()) {

            ModNetwork.CHANNEL.send(
                    PacketDistributor.PLAYER.with(() -> player),
                    new FrozenEntityPacket(entity.getId())
            );
        }
    }

    public static boolean isFrozen(Entity entity) {
        return entity.getPersistentData().getBoolean(FROZEN_TAG);
    }
}
