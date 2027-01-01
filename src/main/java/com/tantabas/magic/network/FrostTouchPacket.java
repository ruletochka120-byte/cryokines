package com.tantabas.magic.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class FrostTouchPacket {

    public FrostTouchPacket() {}

    public static void encode(FrostTouchPacket packet, FriendlyByteBuf buffer) {}

    public static FrostTouchPacket decode(FriendlyByteBuf buffer) {
        return new FrostTouchPacket();
    }

    public static void handle(
            FrostTouchPacket packet,
            Supplier<NetworkEvent.Context> context
    ) {
        NetworkEvent.Context ctx = context.get();

        ctx.enqueueWork(() -> {
            ServerPlayer player = ctx.getSender();

            if (player == null) return;

            Vec3 start = player.getEyePosition();
            Vec3 direction = player.getLookAngle();
            Vec3 end = start.add(direction.scale(70.0));

            AABB searchBox = player.getBoundingBox()
                    .expandTowards(end.subtract(start))
                    .inflate(1.0);

            EntityHitResult hit = ProjectileUtil.getEntityHitResult(
                    player,
                    start,
                    end,
                    searchBox,
                    entity -> entity != player
                            && entity instanceof LivingEntity
                            && entity.isPickable()
                            && !entity.isSpectator(),
                    70.0 * 70.0
            );

            if (hit == null) return;

            Entity target = hit.getEntity();

            if (target instanceof LivingEntity living) {
                living.addEffect(new MobEffectInstance(
                        MobEffects.MOVEMENT_SLOWDOWN,
                        Integer.MAX_VALUE,
                        10,
                        false,
                        false,
                        true
                ));

                living.setDeltaMovement(Vec3.ZERO);
                living.hurtMarked = true;

                if (living instanceof Mob mob) {
                    mob.setNoAi(true);
                }
            }
        });

        ctx.setPacketHandled(true);
    }
}
