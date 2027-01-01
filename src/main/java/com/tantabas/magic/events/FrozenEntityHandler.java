package com.tantabas.magic.events;

import com.tantabas.magic.TantabasMagic;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;

import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = TantabasMagic.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class FrozenEntityHandler {

    public static final String FROZEN_TAG = "tantabasmagic_frozen";

    private static void updateFrozenEntity(Entity entity) {

        if (entity instanceof Mob mob) {
            mob.setNoAi(true);
        }

        if (entity.onGround()) {
            entity.setDeltaMovement(0, 0, 0);
            entity.fallDistance = 0;
        } else {
            double verticalSpeed = entity.getDeltaMovement().y;

            entity.setDeltaMovement(0, verticalSpeed, 0);

            // Не допускаем урона от падения.
            entity.fallDistance = 0;
        }
    }

    @SubscribeEvent
    public static void onEntityJoin(EntityJoinLevelEvent event) {

        if (event.getLevel().isClientSide()) {
            return;
        }

        Entity entity = event.getEntity();

        if (entity.getPersistentData().getBoolean(FROZEN_TAG)) {
            updateFrozenEntity(entity);
        }
    }

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {

        if (event.getEntity().level().isClientSide()) {
            return;
        }

        if (event.getEntity().getPersistentData().getBoolean(FROZEN_TAG)) {
            updateFrozenEntity(event.getEntity());
        }
    }

    @SubscribeEvent
    public static void onAttackEntity(AttackEntityEvent event) {

        if (event.getEntity().level().isClientSide()) {
            return;
        }

        if (event.getTarget().getPersistentData().getBoolean(FROZEN_TAG)
                && event.getEntity().getMainHandItem().isEmpty()) {

            event.setCanceled(true);
            event.getTarget().discard();
        }
    }
}
