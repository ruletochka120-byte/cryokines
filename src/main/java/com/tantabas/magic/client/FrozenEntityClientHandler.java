package com.tantabas.magic.client;

import com.tantabas.magic.network.FrozenEntitySync;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

public class FrozenEntityClientHandler {

    public static void handle(int entityId) {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.level == null) {
            return;
        }

        Entity entity = minecraft.level.getEntity(entityId);

        if (entity == null) {
            return;
        }

        entity.getPersistentData().putBoolean(
                FrozenEntitySync.FROZEN_TAG,
                true
        );
    }
}
