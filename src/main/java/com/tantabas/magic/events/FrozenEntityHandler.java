package com.tantabas.magic.events;

import com.tantabas.magic.TantabasMagic;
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

    @SubscribeEvent
    public static void onEntityJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) return;

        if (event.getEntity() instanceof Mob mob
                && mob.getPersistentData().getBoolean(FROZEN_TAG)) {
            mob.setNoAi(true);
            mob.setDeltaMovement(0, 0, 0);
        }
    }

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        if (event.getEntity().level().isClientSide()) return;

        if (event.getEntity().getPersistentData().getBoolean(FROZEN_TAG)) {
            event.getEntity().setDeltaMovement(0, 0, 0);
            event.getEntity().fallDistance = 0;

            if (event.getEntity() instanceof Mob mob) {
                mob.setNoAi(true);
            }
        }
    }

    @SubscribeEvent
    public static void onAttackEntity(AttackEntityEvent event) {
        if (event.getEntity().level().isClientSide()) return;

        if (event.getTarget().getPersistentData().getBoolean(FROZEN_TAG)
                && event.getEntity().getMainHandItem().isEmpty()) {

            event.setCanceled(true);
            event.getTarget().discard();
        }
    }
}
