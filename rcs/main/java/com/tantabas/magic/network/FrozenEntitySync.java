package com.tantabas.magic.network;

import net.minecraft.world.entity.Entity;

public class FrozenEntitySync {

    public static final String FROZEN_TAG = "tantabasmagic_frozen";

    public static void freeze(Entity entity) {
        if (entity == null || entity.level().isClientSide()) {
            return;
        }

        entity.getPersistentData().putBoolean(FROZEN_TAG, true);
        entity.setDeltaMovement(0, 0, 0);
        entity.hurtMarked = true;
    }

    public static boolean isFrozen(Entity entity) {
        return entity.getPersistentData().getBoolean(FROZEN_TAG);
    }
}
